package tn.esptit.nourbouguerra.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esptit.nourbouguerra.Repository.SubscriptionRepository;
import tn.esptit.nourbouguerra.entities.Subscription;
import tn.esptit.nourbouguerra.services.interfaces.ISubscriptionServices;

import java.util.List;
@AllArgsConstructor
@Service
public class SubscriptionServicesImpl implements ISubscriptionServices {
    SubscriptionRepository subscriptionRepository;

    @Override
    public List<Subscription> retriveAllSubscriptions() {
        return subscriptionRepository.findAll();

    }

    @Override
    public Subscription addSubscription(Subscription Subscription) {
        return subscriptionRepository.save(Subscription);
    }

    @Override
    public Subscription UpdateSubscription(Subscription Subscription) {
        return subscriptionRepository.save(Subscription);
    }

    @Override
    public Subscription retriveSubscription(Long numSubscription) {
        return subscriptionRepository.findById(numSubscription).orElse(null);
    }

    @Override
    public void deleteSubscription(Long numSubscription) {
        subscriptionRepository.deleteById(numSubscription);

    }
}
