package jar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    /**
     * Serves the main visitor registration page.
     * This will be the landing page for visitors.
     */
    @GetMapping("/")
    public String visitorRegisterPage() {
        return "visitor-register"; // This corresponds to visitor-register.html
    }

    /**
     * Serves the OTP verification page.
     * We will redirect the user here after they submit the registration form.
     */
    @GetMapping("/verify-otp")
    public String visitorOtpPage() {
        return "visitor-otp"; // This corresponds to visitor-otp.html
    }

    /**
     * Serves the success page.
     * Shown after a successful check-in.
     */
    @GetMapping("/success")
    public String visitorSuccessPage() {
        return "visitor-success"; // This corresponds to visitor-success.html
    }
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Corresponds to login.html
    }
    
}
