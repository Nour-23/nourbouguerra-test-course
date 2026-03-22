package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Registration;
import tn.esptit.nourbouguerra.entities.Support;

import java.util.List;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    @Query("SELECT r.numWeek FROM Registration r " +
            "WHERE r.course.instructor.numInstructor = :id " +
            "AND r.course.typeSu = :support")
    List<Integer> numWeeksCourseOfInstructorBySupport(@Param("id") Long id,
                                                      @Param("support") Support support);
}
