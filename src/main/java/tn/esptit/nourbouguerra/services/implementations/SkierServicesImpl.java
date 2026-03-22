package tn.esptit.nourbouguerra.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esptit.nourbouguerra.Repository.CourseRepository;
import tn.esptit.nourbouguerra.Repository.PisteRepository;
import tn.esptit.nourbouguerra.Repository.RegistrationRepository;
import tn.esptit.nourbouguerra.Repository.SkierRepository;
import tn.esptit.nourbouguerra.entities.*;
import tn.esptit.nourbouguerra.services.interfaces.ISkierServices;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
@AllArgsConstructor
@Service
public class SkierServicesImpl implements ISkierServices {
    SkierRepository skierRepository;
    PisteRepository pisteRepository;
    CourseRepository  courseRepository;
    RegistrationRepository registrationRepository;
    @Override
    public List<Skier> retriveAllSkiers() {
        return skierRepository.findAll();

    }

    @Override
    public Skier addSkier(Skier Skier) {
        return skierRepository.save(Skier);
    }

    @Override
    public Skier UpdateSkier(Skier Skier) {
        return skierRepository.save(Skier);
    }

    @Override
    public Skier retriveSkier(Long numSkier) {
        return skierRepository.findById(numSkier).orElse(null);
    }

    @Override
    public void deleteSkier(Long numSkier) {
        skierRepository.deleteById(numSkier);

    }
    @Override
    public Skier assignSkierToPiste(Long numSkier, Long numPiste) {

        Skier skier = skierRepository.findById(numSkier).orElse(null);
        Piste piste = pisteRepository.findById(numPiste).orElse(null);

        skier.getPistes().add(piste);

        return skierRepository.save(skier);

    }
    @Override
    public Skier addSkierAndAssignToCourse(Skier skier, Long numCourse) {

        Course course = courseRepository.findById(numCourse).orElse(null);
        skierRepository.save(skier);
        Registration reg = new Registration();
        reg.setSkier(skier);
        reg.setCourse(course);

        registrationRepository.save(reg);

        return skier;
    }
    @Override
    public List<Skier> retrieveSkiersBySubscriptionType(TypeSubscription type) {
        return skierRepository.retrieveBySubscriptionType(type);
    }
}