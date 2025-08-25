package jar.service;



import jar.dto.OtpVerificationRequestDto;
import jar.dto.VisitorRequestDto;
import jar.dto.VisitUpdateDto; // <-- IMPORT THIS
import jar.model.Visit;
import jar.model.VisitStatus;
import jar.model.Visitor;
import jar.repository.VisitRepository;
import jar.repository.VisitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate; // <-- IMPORT THIS
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class VisitorService {

    @Autowired
    private VisitorRepository visitorRepository;

    @Autowired
    private VisitRepository visitRepository;

    @Autowired
    private EmailService emailService;

    // Inject the SimpMessagingTemplate to send messages over WebSocket
    @Autowired
    private SimpMessagingTemplate messagingTemplate; // <-- ADD THIS

    private static final int OTP_EXPIRATION_MINUTES = 5;

    @Transactional
    public void registerVisitorAndSendOtp(VisitorRequestDto request) {
        Visitor visitor = visitorRepository.findByEmail(request.email())
                .orElseGet(() -> {
                    Visitor newVisitor = new Visitor();
                    newVisitor.setName(request.name());
                    newVisitor.setEmail(request.email());
                    newVisitor.setPhoneNumber(request.phoneNumber());
                    return visitorRepository.save(newVisitor);
                });

        String otp = generateOtp();

        Visit visit = new Visit();
        visit.setVisitor(visitor);
        visit.setPurpose(request.purpose());
        visit.setStatus(VisitStatus.WAITING_FOR_OTP);
        visit.setOtp(otp);
        visit.setOtpExpiresAt(LocalDateTime.now().plusMinutes(OTP_EXPIRATION_MINUTES));

        visitRepository.save(visit);
        emailService.sendOtpEmail(visitor.getEmail(), otp);
    }

    @Transactional
    public void verifyOtpAndCheckIn(OtpVerificationRequestDto request) {
        Visit visit = visitRepository.findByOtp(request.otp())
                .orElseThrow(() -> new IllegalArgumentException("Invalid OTP. Please try again."));

        if (LocalDateTime.now().isAfter(visit.getOtpExpiresAt())) {
            visit.setStatus(VisitStatus.OTP_EXPIRED);
            visitRepository.save(visit);
            throw new IllegalStateException("OTP has expired. Please register again.");
        }

        visit.setStatus(VisitStatus.CHECKED_IN);
        visit.setCheckInTime(LocalDateTime.now());
        visit.setOtp(null);
        visit.setOtpExpiresAt(null);

        Visit savedVisit = visitRepository.save(visit); // <-- Save and get the updated visit

        // ---- START OF NEW CODE ----
        // After successful check-in, create a DTO and send it to the "/topic/dashboard"
        VisitUpdateDto updateDto = new VisitUpdateDto(
            savedVisit.getVisitor().getName(),
            savedVisit.getPurpose(),
            savedVisit.getCheckInTime(),
            savedVisit.getStatus().toString()
        );

        messagingTemplate.convertAndSend("/topic/dashboard", updateDto);
        // ---- END OF NEW CODE ----
    }
    /**
     * --- NEW METHOD ---
     * Manually checks out a visitor by their visit ID.
     * @param visitId The ID of the visit to check out.
     */
    @Transactional
    public void checkOutVisitor(Long visitId) {
        Visit visit = visitRepository.findById(visitId)
            .orElseThrow(() -> new IllegalArgumentException("Visit not found with ID: " + visitId));

        if (visit.getStatus() == VisitStatus.CHECKED_IN) {
            visit.setStatus(VisitStatus.CHECKED_OUT);
            visit.setCheckOutTime(LocalDateTime.now());
            visitRepository.save(visit);
        } else {
            // Optionally handle cases where the visitor is not checked in
            throw new IllegalStateException("Visitor is not currently checked in.");
        }
    }
    private String generateOtp() {
        Random random = new Random();
        int otpNumber = 100000 + random.nextInt(900000);
        return String.valueOf(otpNumber);
    }
}
