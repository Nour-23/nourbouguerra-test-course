package tn.esptit.nourbouguerra.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esptit.nourbouguerra.entities.Subscription;
import tn.esptit.nourbouguerra.services.interfaces.ISubscriptionServices;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/subscription")
@AllArgsConstructor
public class SubscriptionController {
    private final ISubscriptionServices subscriptionServices;

    @PostMapping("/add")
    public Subscription addSubscription(@RequestBody Subscription subscription)
    {
        return  subscriptionServices.addSubscription(subscription);
    }

    @PutMapping("/update")
    public Subscription updateSubscription(@RequestBody Subscription subscription)
    {
        return subscriptionServices.UpdateSubscription(subscription);
    }
    @GetMapping("/retrieve/{numSubscription}")
    public Subscription retrieveSubscription(@PathVariable("numSubscription") Long numSubscription)
    {
        return subscriptionServices.retriveSubscription(numSubscription);
    }
    @DeleteMapping("/remove/{numSubscription}")
    public  void removeSubscription(@PathVariable("numSubscription") Long numSubscription)
    {
        subscriptionServices.deleteSubscription(numSubscription);
    }
    @GetMapping("/retrieve-all")
    public List<Subscription> retrieveAllSubscription(  )
    {
        return subscriptionServices.retriveAllSubscriptions();
    }
    @GetMapping("/subscriptions/{start}/{end}")
    public List<Subscription> getSubsByDates(@PathVariable LocalDate start,
                                             @PathVariable LocalDate end) {
        return subscriptionServices.retrieveSubscriptionsByDates(start, end);
    }
}