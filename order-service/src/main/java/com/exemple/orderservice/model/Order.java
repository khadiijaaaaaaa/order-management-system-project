package com.exemple.orderservice.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private String id;
    private String productId;
    private int quantity;
    private double totalPrice;
}
