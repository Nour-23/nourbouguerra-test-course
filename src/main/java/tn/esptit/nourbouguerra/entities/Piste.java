package tn.esptit.nourbouguerra.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Piste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numPiste ;
    private String namePiste;
    @Enumerated(EnumType.STRING)
    private Color typeC;
    private  int lenght;
    private int slope;
    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Skier> skiers;
}


