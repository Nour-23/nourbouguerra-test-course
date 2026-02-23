package tn.esptit.nourbouguerra.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Registration implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numRegistration;
    private  int numWeek;
    @ManyToOne
    private  Course course;
    @ManyToOne
    private  Skier skier;


}
