package jar.repository;


import jar.model.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {
    // Custom method to find a visit by its OTP
    Optional<Visit> findByOtp(String otp);
}
