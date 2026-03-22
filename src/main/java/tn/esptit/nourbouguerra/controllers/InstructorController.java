package tn.esptit.nourbouguerra.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esptit.nourbouguerra.entities.Instructor;
import tn.esptit.nourbouguerra.services.interfaces.IInstructorServices;

import java.util.List;

@RestController
@RequestMapping("/instructor")
@AllArgsConstructor
public class InstructorController {
    private final IInstructorServices instructorServices;

    @PostMapping("/add")
    public Instructor addInstructor(@RequestBody Instructor instructor)
    {
        return  instructorServices.addInstructor(instructor);
    }

    @PutMapping("/update")
    public Instructor updateInstructor(@RequestBody Instructor instructor)
    {
        return instructorServices.UpdateInstructor(instructor);
    }
    @GetMapping("/retrieve/{numInstructor}")
    public Instructor retrieveInstructor(@PathVariable("numInstructor") Long numInstructor)
    {
        return instructorServices.retriveInstructor(numInstructor);
    }
    @DeleteMapping("/remove/{numInstructor}")
    public  void removeInstructor(@PathVariable("numInstructor") Long numInstructor)
    {
         instructorServices.deleteInstructor(numInstructor);
    }
    @GetMapping("/retrieve-all")
    public List<Instructor> retrieveAllInstructor(  )
    {
        return instructorServices.retriveAllInstructors();
    }
    @PostMapping("/add-and-assign/{idCourse}")
    public Instructor addInstructor(@RequestBody Instructor instructor,
                                    @PathVariable Long numCourse) {

        return instructorServices.addInstructorAndAssignToCourse(instructor, numCourse);
    }


}

