package jar.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record OtpVerificationRequestDto(
    @NotEmpty(message = "OTP cannot be empty")
    @Size(min = 6, max = 6, message = "OTP must be 6 digits")
    String otp
) {}
