package tn.esptit.nourbouguerra.services.implementations;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import tn.esptit.nourbouguerra.Repository.PisteRepository;
import tn.esptit.nourbouguerra.entities.Piste;
import tn.esptit.nourbouguerra.services.interfaces.IPisteServices;

import java.util.List;


@AllArgsConstructor
@Service
public class PisteServicesImpl implements IPisteServices {

    PisteRepository pisteRepository;

    @Override
    public List<Piste> retriveAllPistes() {
        return pisteRepository.findAll();

    }

    @Override
    public Piste addPiste(Piste Piste) {
        return pisteRepository.save(Piste);
    }

    @Override
    public Piste UpdatePiste(Piste Piste) {
        return pisteRepository.save(Piste);
    }

    @Override
    public Piste retrivePiste(Long numPiste) {
        return pisteRepository.findById(numPiste).orElse(null);
    }

    @Override
    public void deletePiste(Long numPiste) {
        pisteRepository.deleteById(numPiste);

    }
}
