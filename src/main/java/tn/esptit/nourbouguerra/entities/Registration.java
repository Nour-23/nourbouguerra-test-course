package tn.esptit.nourbouguerra.entities;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numRegistration;
    private  int numWeek;
    @ManyToOne
    private  Course course;
    @ManyToOne
    private  Skier skier;


}
