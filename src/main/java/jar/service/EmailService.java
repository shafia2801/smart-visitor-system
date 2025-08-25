package jar.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String to, String otp) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("your-email@gmail.com"); // Should be same as in application.properties
            message.setTo(to);
            message.setSubject("Your One-Time Password (OTP) for Entry");
            message.setText("Welcome! Your OTP for check-in is: " + otp +
                            "\nThis OTP is valid for 5 minutes.");
            mailSender.send(message);
        } catch (Exception e) {
            // In a real application, you'd want more robust error handling and logging
            throw new RuntimeException("Failed to send OTP email: " + e.getMessage());
        }
    }
}
