package tn.esptit.nourbouguerra.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esptit.nourbouguerra.entities.Skier;
import tn.esptit.nourbouguerra.entities.TypeSubscription;
import tn.esptit.nourbouguerra.services.interfaces.ISkierServices;

import java.util.List;

@RestController
@RequestMapping("/skier")
@AllArgsConstructor
public class SkierController {
    private final ISkierServices skierServices;

    @PostMapping("/add")
    public Skier addSkier(@RequestBody Skier skier)
    {
        return  skierServices.addSkier(skier);
    }

    @PutMapping("/update")
    public Skier updateSkier(@RequestBody Skier skier)
    {
        return skierServices.UpdateSkier(skier);
    }
    @GetMapping("/retrieve/{numSkier}")
    public Skier retrieveSkier(@PathVariable("numSkier") Long numSkier)
    {
        return skierServices.retriveSkier(numSkier);
    }
    @DeleteMapping("/remove/{numSkier}")
    public  void removeSkier(@PathVariable("numSkier") Long numSkier)
    {
        skierServices.deleteSkier(numSkier);
    }
    @GetMapping("/retrieve-all")
    public List<Skier> retrieveAllSkier(  )
    {
        return skierServices.retriveAllSkiers();
    }
    @PutMapping("/assign-piste/{numSkier}/{numPiste}")
    public Skier assignPiste(@PathVariable Long numSkier,
                             @PathVariable Long numPiste) {

        return skierServices.assignSkierToPiste(numSkier, numPiste);
    }
    @PostMapping("/add-skier-course/{numCourse}")
    public Skier addSkier(@RequestBody Skier skier,
                          @PathVariable Long numCourse) {

        return skierServices.addSkierAndAssignToCourse(skier, numCourse);
    }
    @GetMapping("/skiers/{type}")
    public List<Skier> getSkiers(@PathVariable TypeSubscription type) {
        return skierServices.retrieveSkiersBySubscriptionType(type);
    }
}