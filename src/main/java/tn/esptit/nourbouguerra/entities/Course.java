package tn.esptit.nourbouguerra.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Course implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numCourse;
    private int level;
    private Float price;
    private int timeSolt;
    @Enumerated(EnumType.STRING)
    private TypeCourse typeCo;
    @Enumerated(EnumType.STRING)
    private Support typeSu;
    @OneToMany (cascade = CascadeType.ALL,mappedBy = "course")
    private Set<Registration> Registrations;
    @ManyToOne
    private Instructor instructor;
}
