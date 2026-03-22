package tn.esptit.nourbouguerra.services.interfaces;

import tn.esptit.nourbouguerra.entities.Registration;
import tn.esptit.nourbouguerra.entities.Support;

import java.util.List;

public interface IRegistrationServices {
    List<Registration> retriveAllRegistrations();
    Registration addRegistration(Registration Registration);
    Registration UpdateRegistration(Registration Registration);
    Registration retriveRegistration(Long numRegistration);
    void deleteRegistration(Long numRegistration);
    Registration addRegistrationAndAssignToSkier(Registration registration, Long numSkier);
    Registration assignRegistrationToCourse(Long numRegistration, Long numCourse);
    Registration addRegistrationAndAssignToSkierAndCourse(Registration registration, Long numSkier, Long numCourse);
    List<Integer> numWeeksCourseOfInstructorBySupport(Long numInstructor, Support support);
}

