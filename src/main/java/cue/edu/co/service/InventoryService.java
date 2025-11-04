package cue.edu.co.service;


import cue.edu.co.model.Product;
import cue.edu.co.repository.ProductRepository;
import cue.edu.co.exception.ProductNotFoundException;
import java.util.Collection;
import java.util.Optional;

public class InventoryService {

    private final ProductRepository repo;

    public InventoryService(ProductRepository repo) {
        this.repo = repo;
    }

    public void addProduct(Product p) {
        Optional<Product> existing = repo.findById(p.getId());
        if (existing.isPresent()) {
            Product old = existing.get();
            old.setQuantity(old.getQuantity() + p.getQuantity());
            repo.save(old);
        } else {
            repo.save(p);
        }
    }

    public boolean removeStock(String productId, int qty) {
        Optional<Product> opt = repo.findById(productId);
        if (opt.isEmpty()) {
            throw new ProductNotFoundException(productId);
        }
        Product p = opt.get();
        if (p.getQuantity() < qty) {
            return false;
        }
        p.setQuantity(p.getQuantity() - qty);
        repo.save(p);
        return true;
    }

    public Collection<Product> listAll() {
        return repo.findAll();
    }
}
