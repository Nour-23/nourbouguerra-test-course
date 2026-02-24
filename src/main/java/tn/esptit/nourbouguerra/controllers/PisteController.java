package tn.esptit.nourbouguerra.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esptit.nourbouguerra.entities.Piste;
import tn.esptit.nourbouguerra.services.interfaces.IPisteServices;

import java.util.List;

@RestController
@RequestMapping("/piste")
@AllArgsConstructor
public class PisteController {
    private final IPisteServices pisteServices;

    @PostMapping("/add")
    public Piste addPiste(@RequestBody Piste piste)
    {
        return  pisteServices.addPiste(piste);
    }

    @PutMapping("/update")
    public Piste updatePiste(@RequestBody Piste piste)
    {
        return pisteServices.UpdatePiste(piste);
    }
    @GetMapping("/retrieve/{numPiste}")
    public Piste retrievePiste(@PathVariable("numPiste") Long numPiste)
    {
        return pisteServices.retrivePiste(numPiste);
    }
    @DeleteMapping("/remove/{numPiste}")
    public  void removePiste(@PathVariable("numPiste") Long numPiste)
    {
        pisteServices.deletePiste(numPiste);
    }
    @GetMapping("/retrieve-all")
    public List<Piste> retrieveAllPiste(  )
    {
        return pisteServices.retriveAllPistes();
    }
}
