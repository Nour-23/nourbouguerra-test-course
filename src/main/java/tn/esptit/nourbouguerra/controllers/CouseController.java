package tn.esptit.nourbouguerra.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esptit.nourbouguerra.entities.Course;
import tn.esptit.nourbouguerra.services.interfaces.ICourseServices;

import java.util.List;

@RestController
@RequestMapping("/course")
@AllArgsConstructor
public class CouseController {
   private final ICourseServices courseServices;

    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course)
    {
        return  courseServices.addCourse(course);
    }

    @PutMapping("/update")
    public Course updateCourse(@RequestBody Course course)
    {
        return courseServices.updateCourse(course);
    }
    @GetMapping("/retrieve/{numCourse}")
    public Course retrieveCourse(@PathVariable("numCourse") Long numCourse)
    {
        return courseServices.retrieveCourse(numCourse);
    }
    @DeleteMapping("/remove/{numCourse}")
    public  void removeCourse(@PathVariable("numCourse") Long numCourse)
    {
         courseServices.retrieveCourse(numCourse);
    }
    @GetMapping("/retrieve-all")
    public List<Course> retrieveAllCourse(  )
    {
        return courseServices.retrieveAllCourse();
    }
}
