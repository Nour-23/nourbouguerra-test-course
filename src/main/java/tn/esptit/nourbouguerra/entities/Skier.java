package tn.esptit.nourbouguerra.entities;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Skier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numSkier ;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String city;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "skier")
    private Set<Registration> registrations;

    @ManyToMany(cascade = CascadeType.ALL,mappedBy = "skiers")
    private Set<Piste> pistes;
    @OneToOne(cascade = CascadeType.ALL)
    private Subscription subscription;



}
