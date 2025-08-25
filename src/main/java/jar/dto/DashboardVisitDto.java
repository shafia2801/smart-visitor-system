package jar.dto;



import jar.model.Visit;
import jar.model.VisitStatus;
import jar.model.Visitor;

import java.time.LocalDateTime;

// A record to represent a visitor for the dashboard
record DashboardVisitorDto(
    Long id,
    String name,
    String phoneNumber
) {
    public static DashboardVisitorDto fromEntity(Visitor visitor) {
        return new DashboardVisitorDto(
            visitor.getId(),
            visitor.getName(),
            visitor.getPhoneNumber()
        );
    }
}

// A record to represent a visit for the dashboard
public record DashboardVisitDto(
    Long id,
    String purpose,
    LocalDateTime checkInTime,
    VisitStatus status, // <-- ADD THIS FIELD
    DashboardVisitorDto visitor
) {
    public static DashboardVisitDto fromEntity(Visit visit) {
        return new DashboardVisitDto(
            visit.getId(),
            visit.getPurpose(),
            visit.getCheckInTime(),
            visit.getStatus(), // <-- ADD THIS FIELD
            DashboardVisitorDto.fromEntity(visit.getVisitor())
        );
    }
}
