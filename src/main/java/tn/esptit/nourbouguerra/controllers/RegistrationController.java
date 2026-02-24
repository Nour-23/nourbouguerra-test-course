package tn.esptit.nourbouguerra.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esptit.nourbouguerra.entities.Registration;
import tn.esptit.nourbouguerra.services.interfaces.IRegistrationServices;

import java.util.List;

@RestController
@RequestMapping("/Registration")
@AllArgsConstructor
public class RegistrationController {
    private final IRegistrationServices registrationServices ;

    @PostMapping("/add")
    public Registration addRegistration(@RequestBody Registration registration)
    {
        return  registrationServices.addRegistration(registration);
    }

    @PutMapping("/update")
    public Registration updateRegistration(@RequestBody Registration registration)
    {
        return registrationServices.UpdateRegistration(registration);
    }
    @GetMapping("/retrieve/{numRegistration}")
    public Registration retrieveRegistration(@PathVariable("numRegistration") Long numRegistration)
    {
        return registrationServices.retriveRegistration(numRegistration);
    }
    @DeleteMapping("/remove/{numRegistration}")
    public  void removeRegistration(@PathVariable("numRegistration") Long numRegistration)
    {
        registrationServices.deleteRegistration(numRegistration);
    }
    @GetMapping("/retrieve-all")
    public List<Registration> retrieveAllRegistration(  )
    {
        return registrationServices.retriveAllRegistrations();
    }
}

