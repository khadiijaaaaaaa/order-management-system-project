package com.exemple.productservice.service;

import com.exemple.productservice.exception.NotFoundException;
import com.exemple.productservice.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Service en mémoire qui gère la liste de produits.
 * J'ai centralisé la logique ici (contre controller fat).
 */
@Service
public class ProductService {

    private final Map<String, Product> store = new LinkedHashMap<>();

    public ProductService() {
        // données initiales demandées par le TP
        Product p1 = new Product("1", "Laptop", 1200.0);
        Product p2 = new Product("2", "Phone", 800.0);
        store.put(p1.getId(), p1);
        store.put(p2.getId(), p2);
    }

    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    public Product findById(String id) {
        Product p = store.get(id);
        if (p == null) throw new NotFoundException("Produit non trouvé avec id: " + id);
        return p;
    }

    public Product create(Product product) {
        if (product.getId() == null || product.getId().isBlank()) {
            // génération d'un id simple si non fourni
            product.setId(UUID.randomUUID().toString());
        } else if (store.containsKey(product.getId())) {
            throw new IllegalArgumentException("Un produit existe déjà avec cet id: " + product.getId());
        }
        store.put(product.getId(), product);
        return product;
    }

    public Product update(String id, Product changes) {
        Product existing = store.get(id);
        if (existing == null) throw new NotFoundException("Produit non trouvé avec id: " + id);

        // Mise à jour des champs (simple logique)
        if (changes.getName() != null && !changes.getName().isBlank()) existing.setName(changes.getName());
        if (changes.getPrice() != 0) existing.setPrice(changes.getPrice());

        store.put(id, existing);
        return existing;
    }

    public void delete(String id) {
        Product removed = store.remove(id);
        if (removed == null) throw new NotFoundException("Produit non trouvé avec id: " + id);
    }
}
