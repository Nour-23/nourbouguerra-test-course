package tn.esptit.nourbouguerra.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esptit.nourbouguerra.Repository.CourseRepository;
import tn.esptit.nourbouguerra.Repository.RegistrationRepository;
import tn.esptit.nourbouguerra.Repository.SkierRepository;
import tn.esptit.nourbouguerra.entities.*;
import tn.esptit.nourbouguerra.services.interfaces.IRegistrationServices;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
@AllArgsConstructor
@Service

public class RegistrationServicesImpl implements IRegistrationServices {
    RegistrationRepository registrationRepository;
     SkierRepository skierRepository;
     CourseRepository courseRepository;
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

    @Override
    public Registration addRegistrationAndAssignToSkier(Registration registration, Long numSkier) {

        Skier skier = skierRepository.findById(numSkier).orElse(null);

        registration.setSkier(skier);

        return registrationRepository.save(registration);
    }
    @Override
    public Registration assignRegistrationToCourse(Long numRegistration, Long numCourse) {

        Registration reg = registrationRepository.findById(numRegistration).orElse(null);
        Course course = courseRepository.findById(numCourse).orElse(null);
        reg.setCourse(course);
        return registrationRepository.save(reg);
    }
    @Override
    public Registration addRegistrationAndAssignToSkierAndCourse(Registration registration,
                                                                 Long numSkier,
                                                                 Long numCourse) {

        Skier skier = skierRepository.findById(numSkier)
                .orElseThrow(() -> new RuntimeException("Skier not found"));

        Course course = courseRepository.findById(numCourse)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (course.getTypeCo() == TypeCourse.COLLECTIVE_CHILD ||
                course.getTypeCo() == TypeCourse.COLLECTIVE_ADULT) {

            if (course.getRegistrations().size() >= 6) {
                throw new RuntimeException("Course is full");
            }
        }

        int age = Period.between(skier.getDateOfBirth(), LocalDate.now()).getYears();

        if (course.getTypeCo() == TypeCourse.COLLECTIVE_CHILD && age > 12) {
            throw new RuntimeException("Too old for children course");
        }

        if (course.getTypeCo() == TypeCourse.COLLECTIVE_ADULT && age < 13) {
            throw new RuntimeException("Too young for adult course");
        }

        registration.setSkier(skier);
        registration.setCourse(course);


        return registrationRepository.save(registration);
    }
    @Override
    public List<Integer> numWeeksCourseOfInstructorBySupport(Long numInstructor, Support support) {
        return registrationRepository.numWeeksCourseOfInstructorBySupport(numInstructor, support);
    }
}
