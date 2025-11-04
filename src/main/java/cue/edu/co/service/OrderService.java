package cue.edu.co.service;

import cue.edu.co.model.Order;
import cue.edu.co.repository.OrderRepository;
import cue.edu.co.exception.InsufficientStockException;
import cue.edu.co.exception.ProductNotFoundException;

import java.util.UUID;

public class OrderService {

    private final OrderRepository orderRepo;
    private final InventoryService inventory;
    private final NotificationService notifier;

    public OrderService(OrderRepository orderRepo, InventoryService inventory, NotificationService notifier) {
        this.orderRepo = orderRepo;
        this.inventory = inventory;
        this.notifier = notifier;
    }

    public Order createOrder(String productId, int qty, String email) {
        boolean ok;
        try {
            ok = inventory.removeStock(productId, qty);
        } catch (ProductNotFoundException e) {
            throw new ProductNotFoundException(productId);
        }

        if (!ok) {
            throw new InsufficientStockException("Stock insuficiente para producto con ID: " + productId);
        }

        Order order = new Order(UUID.randomUUID().toString(), productId, qty);
        order.setStatus(Order.OrderStatus.CONFIRMED);
        orderRepo.save(order);
        notifier.notifyOrderCreated(email, order);
        return order;
    }
}
