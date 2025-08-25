package jar.dto;


import jar.model.Visit;
import jar.model.VisitStatus;

import java.time.LocalDateTime;

public record VisitHistoryDto(
    Long id,
    String visitorName,
    String visitorEmail,
    String visitorPhoneNumber,
    String purpose,
    LocalDateTime checkInTime,
    LocalDateTime checkOutTime,
    VisitStatus status
) {
    // Factory method to easily convert a Visit entity to this DTO
    public static VisitHistoryDto fromEntity(Visit visit) {
        return new VisitHistoryDto(
            visit.getId(),
            visit.getVisitor().getName(),
            visit.getVisitor().getEmail(),
            visit.getVisitor().getPhoneNumber(),
            visit.getPurpose(),
            visit.getCheckInTime(),
            visit.getCheckOutTime(),
            visit.getStatus()
        );
    }
}
