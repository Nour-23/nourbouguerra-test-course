package tn.esptit.nourbouguerra.services.interfaces;
import tn.esptit.nourbouguerra.entities.Skier;

import java.util.List;

public interface ISkierServices {
    List<Skier> retriveAllSkiers();
    Skier addSkier(Skier Skier);
    Skier UpdateSkier(Skier Skier);
    Skier retriveSkier(Long numSkier);
    void deleteSkier(Long numSkier);
}
