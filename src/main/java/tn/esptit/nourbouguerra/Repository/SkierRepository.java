package tn.esptit.nourbouguerra.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esptit.nourbouguerra.entities.TypeSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Skier;
@Repository
public interface SkierRepository extends JpaRepository<Skier, Long> {

    @Query("SELECT s FROM Skier s WHERE s.subscription.typeS = :type")
    List<Skier> retrieveBySubscriptionType(@Param("type") TypeSubscription type);}
