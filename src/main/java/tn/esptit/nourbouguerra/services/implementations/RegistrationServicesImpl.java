package tn.esptit.nourbouguerra.services.implementations;

import tn.esptit.nourbouguerra.Repository.RegistrationRepository;
import tn.esptit.nourbouguerra.entities.Registration;
import tn.esptit.nourbouguerra.services.interfaces.IRegistrationServices;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
public class RegistrationServicesImpl implements IRegistrationServices {
    RegistrationRepository registrationRepository;

    @Override
    public List<Registration> retriveAllRegistrations() {

        return registrationRepository.findAll();

    }

    @Override
    public Registration addRegistration(Registration Registration) {
        return registrationRepository.save(Registration);
    }

    @Override
    public Registration UpdateRegistration(Registration Registration) {
        return registrationRepository.save(Registration);
    }

    @Override
    public Registration retriveRegistration(Long numRegistration) {
        return registrationRepository.findById(numRegistration).orElse(null);
    }

    @Override
    public void deleteRegistration(Long numRegistration) {
        registrationRepository.deleteById(numRegistration);

    }
}
