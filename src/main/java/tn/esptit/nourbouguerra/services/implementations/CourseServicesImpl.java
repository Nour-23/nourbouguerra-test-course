package tn.esptit.nourbouguerra.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esptit.nourbouguerra.Repository.CourseRepository;
import tn.esptit.nourbouguerra.entities.Course;
import tn.esptit.nourbouguerra.services.interfaces.ICourseServices;

import java.util.List;
@AllArgsConstructor
@Service
public class CourseServicesImpl implements ICourseServices {
    private CourseRepository courseRepository ;
    @Override
    public List<Course> retrieveAllCourse() {return courseRepository.findAll();}

    @Override
    public Course addCourse(Course course) {return courseRepository.save(course);}

    @Override
    public Course updateCourse(Course course) {return courseRepository.save(course);}

    @Override
    public Course retrieveCourse(Long numCourse) {return courseRepository.findById(numCourse).orElse(null);}

    @Override
    public void deleteCourse(Long numCourse) {courseRepository.deleteById(numCourse);

    }
}
