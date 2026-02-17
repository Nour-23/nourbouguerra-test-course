package tn.esptit.nourbouguerra.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esptit.nourbouguerra.entities.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
}
