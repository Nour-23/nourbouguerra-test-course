package tn.esptit.nourbouguerra.services.interfaces;

import tn.esptit.nourbouguerra.entities.Course;
import tn.esptit.nourbouguerra.entities.Instructor;


import java.util.List;

public interface IInstructorServices {
    List<Instructor> retriveAllInstructors();
    Instructor addInstructor(Instructor Instructor);
    Instructor UpdateInstructor(Instructor Instructor);
    Instructor retriveInstructor(Long numInstructor);
    void deleteInstructor(Long numInstructor);
    Instructor addInstructorAndAssignToCourse(Instructor instructor, Long numCourse);
}
