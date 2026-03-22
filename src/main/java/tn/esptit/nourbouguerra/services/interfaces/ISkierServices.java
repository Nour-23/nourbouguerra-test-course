package tn.esptit.nourbouguerra.services.interfaces;
import tn.esptit.nourbouguerra.entities.Skier;
import tn.esptit.nourbouguerra.entities.TypeSubscription;

import java.util.List;

public interface ISkierServices {
    List<Skier> retriveAllSkiers();
    Skier addSkier(Skier Skier);
    Skier UpdateSkier(Skier Skier);
    Skier retriveSkier(Long numSkier);
    void deleteSkier(Long numSkier);
    Skier assignSkierToPiste(Long numSkier, Long numPiste);
    Skier addSkierAndAssignToCourse(Skier skier, Long numCourse);
    List<Skier> retrieveSkiersBySubscriptionType(TypeSubscription typeS);
}
