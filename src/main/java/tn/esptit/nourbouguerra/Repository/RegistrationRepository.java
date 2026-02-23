package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Registration;
@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}
