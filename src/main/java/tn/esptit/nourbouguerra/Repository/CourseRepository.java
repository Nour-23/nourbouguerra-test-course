package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Course;
import tn.esptit.nourbouguerra.entities.Piste;
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    interface PisteRepository extends JpaRepository<Piste, Long> {


    }
}
