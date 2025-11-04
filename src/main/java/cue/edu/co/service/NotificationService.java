package cue.edu.co.service;


import cue.edu.co.model.Order;

public interface NotificationService {
    void notifyOrderCreated(String email, Order order);
}
