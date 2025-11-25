package com.exemple.productservice.controller;

import com.exemple.productservice.dto.ApiResponse;
import com.exemple.productservice.model.Product;
import com.exemple.productservice.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * Controller exposant les endpoints /products
 */
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAll() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok(new ApiResponse<>("Liste des produits récupérée", products));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getById(@PathVariable String id) {
        Product product = productService.findById(id);
        return ResponseEntity.ok(new ApiResponse<>("Produit trouvé", product));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Product>> create(@Valid @RequestBody Product product) {
        Product created = productService.create(product);
        URI location = URI.create("/products/" + created.getId());
        return ResponseEntity.created(location).body(new ApiResponse<>("Produit créé", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> update(@PathVariable String id, @Valid @RequestBody Product product) {
        Product updated = productService.update(id, product);
        return ResponseEntity.ok(new ApiResponse<>("Produit mis à jour", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable String id) {
        productService.delete(id);
        return ResponseEntity.ok(new ApiResponse<>("Produit supprimé avec succès", null));
    }
}