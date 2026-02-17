package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esptit.nourbouguerra.entities.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}
