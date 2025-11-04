package cue.edu.co.repository;


import cue.edu.co.model.Order;

import java.util.*;

public class OrderRepository {
    private final Map<String, Order> orders = new LinkedHashMap<>();
    public void save(Order o) { orders.put(o.getId(), o); }
    public Optional<Order> findById(String id) { return Optional.ofNullable(orders.get(id)); }
    public Collection<Order> findAll() { return orders.values(); }
}
