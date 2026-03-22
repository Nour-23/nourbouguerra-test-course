package tn.esptit.nourbouguerra.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esptit.nourbouguerra.Repository.CourseRepository;
import tn.esptit.nourbouguerra.Repository.InstructorRepository;
import tn.esptit.nourbouguerra.entities.Course;
import tn.esptit.nourbouguerra.entities.Instructor;
import tn.esptit.nourbouguerra.services.interfaces.IInstructorServices;

import java.util.List;
@AllArgsConstructor
@Service


public class InstructorServicesImpl implements IInstructorServices {

    InstructorRepository instructorRepository;
     CourseRepository courseRepository;

    @Override
    public List<Instructor> retriveAllInstructors() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor addInstructor(Instructor Instructor) {

        return instructorRepository.save(Instructor);
    }

    @Override
    public Instructor UpdateInstructor(Instructor Instructor) {

        return instructorRepository.save(Instructor);
    }

    @Override
    public Instructor retriveInstructor(Long numInstructor) {

        return instructorRepository.findById(numInstructor).orElse(null);
    }

    @Override
    public void deleteInstructor(Long numInstructor) {
        instructorRepository.deleteById(numInstructor);

    }
    @Override
    public Instructor addInstructorAndAssignToCourse(Instructor instructor, Long numCourse) {

        Course course = courseRepository.findById(numCourse).orElse(null);

        instructorRepository.save(instructor);

        course.setInstructor(instructor);

        courseRepository.save(course);

        return instructor;
    }
}
