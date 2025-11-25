package com.exemple.orderservice.controller;

import com.exemple.orderservice.client.ProductClient;
import com.exemple.orderservice.model.Order;
import com.exemple.orderservice.model.Product;
import com.exemple.orderservice.service.OrderPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/orders") // <-- Ce préfixe s'applique à tout
public class OrderController {

    private final ProductClient productClient;
    private final Map<String, Order> orders = new LinkedHashMap<>();
    private final OrderPublisher orderPublisher;

    public OrderController(ProductClient productClient,OrderPublisher orderPublisher ) {
        this.productClient = productClient;
        this.orderPublisher = orderPublisher;
    }

    //  Créer une commande
    //
    //  LA CORRECTION EST ICI :
    //  @PostMapping("/orders") est devenu @PostMapping
    //  Il est maintenant mappé à POST /orders (grâce au @RequestMapping de la classe)
    //
    @PostMapping
    public Order createOrder(@RequestParam String productId, @RequestParam int quantity) {
        Product product = productClient.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Produit introuvable dans product-service");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantité invalide");
        }

        double total = product.getPrice() * quantity;
        String id = UUID.randomUUID().toString();
        Order order = new Order(id, productId, quantity, total);
        orders.put(id, order);
        orderPublisher.sendOrder(order);
        return order;
    }

    //  Lister toutes les commandes
    //  Mappé à GET /orders
    @GetMapping
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    //  Lire une commande spécifique
    //  Mappé à GET /orders/{id}
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable String id) {
        return orders.get(id);
    }

    //  Modifier la quantité d'une commande
    //  Mappé à PUT /orders/{id}
    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable String id, @RequestParam int quantity) {
        Order order = orders.get(id);
        if (order == null) throw new RuntimeException("Commande introuvable");

        if (quantity <= 0) throw new IllegalArgumentException("Quantité invalide");

        Product product = productClient.getProductById(order.getProductId());
        double newTotal = product.getPrice() * quantity;
        order.setQuantity(quantity);
        order.setTotalPrice(newTotal);

        return order;
    }

    //  Supprimer une commande
    //  Mappé à DELETE /orders/{id}
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable String id) {
        if (orders.remove(id) != null) {
            return "Commande supprimée avec succès";
        } else {
            return "Commande introuvable";
        }
    }
}