package jar.dto;


import java.time.LocalDateTime;

public record VisitUpdateDto(
    String visitorName,
    String purpose,
    LocalDateTime checkInTime,
    String status
) {}
