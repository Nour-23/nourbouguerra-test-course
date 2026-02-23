package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Instructor;
@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
