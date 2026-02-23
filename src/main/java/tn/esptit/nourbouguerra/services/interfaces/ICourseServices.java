package tn.esptit.nourbouguerra.services.interfaces;

import tn.esptit.nourbouguerra.entities.Course;

import java.util.List;

public interface ICourseServices {
    List<Course>retrieveAllCourse();
    Course addCourse(Course course);
    Course updateCourse(Course course);
    Course retrieveCourse(Long numCourse);
    void deleteCourse(Long numCourse);
}
