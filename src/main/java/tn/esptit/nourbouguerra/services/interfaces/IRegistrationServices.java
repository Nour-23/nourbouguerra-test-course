package tn.esptit.nourbouguerra.services.interfaces;

import tn.esptit.nourbouguerra.entities.Registration;

import java.util.List;

public interface IRegistrationServices {
    List<Registration> retriveAllRegistrations();
    Registration addRegistration(Registration Registration);
    Registration UpdateRegistration(Registration Registration);
    Registration retriveRegistration(Long numRegistration);
    void deleteRegistration(Long numRegistration);
}
