package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Skier;
@Repository
public interface SkierRepository extends JpaRepository<Skier, Long> {
}
