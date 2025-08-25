package jar.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record VisitorRequestDto(
    @NotEmpty(message = "Name cannot be empty")
    String name,

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Please provide a valid email address")
    String email,

    String phoneNumber,

    @NotEmpty(message = "Purpose of visit cannot be empty")
    String purpose
) {}
