package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Subscription;
import tn.esptit.nourbouguerra.entities.TypeSubscription;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    @Query("SELECT s FROM Subscription s WHERE s.typeS = :type ORDER BY s.startDate ASC")
    Set<Subscription> getSubscriptionByType(@Param("type") TypeSubscription type);

    @Query("SELECT s FROM Subscription s WHERE s.startDate BETWEEN :start AND :end")
    List<Subscription> retrieveSubscriptionsByDates(@Param("start") LocalDate start,
                                                    @Param("end") LocalDate end);}
