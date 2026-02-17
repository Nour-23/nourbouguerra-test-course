package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esptit.nourbouguerra.entities.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
