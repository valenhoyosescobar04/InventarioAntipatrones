package cue.edu.co.repository;

import cue.edu.co.model.Product;
import java.util.*;


public class ProductRepository {
    private final Map<String, Product> products = new HashMap<>();

    public Optional<Product> findById(String id) { return Optional.ofNullable(products.get(id)); }
    public void save(Product p) { products.put(p.getId(), p); }
    public void delete(String id) { products.remove(id); }
    public Collection<Product> findAll() { return products.values(); }
}

