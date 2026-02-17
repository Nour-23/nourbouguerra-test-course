package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esptit.nourbouguerra.entities.Course;
import tn.esptit.nourbouguerra.entities.Piste;

public interface CourseRepository extends JpaRepository<Course, Long> {
    interface PisteRepository extends JpaRepository<Piste, Long> {


    }
}
