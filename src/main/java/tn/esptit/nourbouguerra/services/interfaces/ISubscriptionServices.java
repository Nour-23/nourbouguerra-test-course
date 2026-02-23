package tn.esptit.nourbouguerra.services.interfaces;

import tn.esptit.nourbouguerra.entities.Subscription;

import java.util.List;

public interface ISubscriptionServices {
    List<Subscription> retriveAllSubscriptions();
    Subscription addSubscription(Subscription Subscription);
    Subscription UpdateSubscription(Subscription Subscription);
    Subscription retriveSubscription(Long numSubscription);
    void deleteSubscription(Long numSubscription);
}
