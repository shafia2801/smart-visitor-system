package jar.repository;


import jar.model.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VisitorRepository extends JpaRepository<Visitor, Long> {
    // Custom method to find a visitor by their email address
    Optional<Visitor> findByEmail(String email);
}

