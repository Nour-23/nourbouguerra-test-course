package tn.esptit.nourbouguerra.services.interfaces;

import tn.esptit.nourbouguerra.entities.Piste;

import java.util.List;

public interface IPisteServices {
    List<Piste> retriveAllPistes();
    Piste addPiste(Piste Piste);
    Piste UpdatePiste(Piste Piste);
    Piste retrivePiste(Long numPiste);
    void deletePiste(Long numPiste);
}
