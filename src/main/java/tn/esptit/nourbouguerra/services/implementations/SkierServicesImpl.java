package tn.esptit.nourbouguerra.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esptit.nourbouguerra.Repository.SkierRepository;
import tn.esptit.nourbouguerra.entities.Skier;
import tn.esptit.nourbouguerra.services.interfaces.ISkierServices;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
@AllArgsConstructor
@Service
public class SkierServicesImpl implements ISkierServices {
    SkierRepository skierRepository;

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
}