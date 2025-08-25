package jar.repository;

import jar.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    // Custom method to find an admin by their username
    Optional<Admin> findByUsername(String username);
}
