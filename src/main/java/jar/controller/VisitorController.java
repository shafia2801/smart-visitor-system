package jar.controller;


import jar.dto.OtpVerificationRequestDto;
import jar.dto.VisitorRequestDto;
import jar.service.VisitorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/visitor")
public class VisitorController {

    @Autowired
    private VisitorService visitorService;

    /**
     * Endpoint for a visitor to register.
     * Receives visitor details, triggers the OTP generation and email sending.
     * @param visitorRequest DTO containing visitor's name, email, etc.
     * @return A success response.
     */
    @PostMapping("/register")
    public ResponseEntity<String> registerVisitor(@Valid @RequestBody VisitorRequestDto visitorRequest) {
        visitorService.registerVisitorAndSendOtp(visitorRequest);
        return ResponseEntity.ok("OTP has been sent to your email address.");
    }

    /**
     * Endpoint for verifying the OTP.
     * Receives the OTP and checks the visitor in if it's valid.
     * @param otpRequest DTO containing the 6-digit OTP.
     * @return A success response upon successful check-in.
     */
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtpAndCheckIn(@Valid @RequestBody OtpVerificationRequestDto otpRequest) {
        visitorService.verifyOtpAndCheckIn(otpRequest);
        return ResponseEntity.ok("Verification successful. You are now checked in.");
    }
}
