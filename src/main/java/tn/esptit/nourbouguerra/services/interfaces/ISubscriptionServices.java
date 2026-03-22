package tn.esptit.nourbouguerra.services.interfaces;

import tn.esptit.nourbouguerra.entities.Subscription;
import tn.esptit.nourbouguerra.entities.TypeSubscription;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface ISubscriptionServices {
    List<Subscription> retriveAllSubscriptions();
    Subscription addSubscription(Subscription Subscription);
    Subscription UpdateSubscription(Subscription Subscription);
    Subscription retriveSubscription(Long numSubscription);
    void deleteSubscription(Long numSubscription);

    Set<Subscription> getSubscriptionByType(TypeSubscription type);
    List<Subscription> retrieveSubscriptionsByDates(LocalDate startDate, LocalDate endDate);}
