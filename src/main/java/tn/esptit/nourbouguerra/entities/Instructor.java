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
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numInstructor;
    private String firstName;
    private String lastName ;
    private LocalDate dateOfHire;
    @OneToMany(cascade = CascadeType.ALL)
    private Set<Course> Courses;


}