package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esptit.nourbouguerra.entities.Subscription;
@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
}
