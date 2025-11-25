package com.exemple.orderservice.client;

import com.exemple.orderservice.model.Order;
import com.exemple.orderservice.model.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProductClient {

    private final RestTemplate restTemplate;

    @Value("${product.service.url}")
    private String productServiceUrl;

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Product getProductById(String id) {
        try {
            String url = productServiceUrl + id;
            return restTemplate.getForObject(url, Product.class);
        } catch (Exception e) {
            System.out.println("Erreur : produit introuvable ou service indisponible → " + e.getMessage());
            return null;
        }
    }
}
