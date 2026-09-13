package com.backend.ecfs.entity;

import jakarta.persistence.*;

@Entity
@Table(name="orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Integer customer_id;
    private Integer product_id;
    private Integer quantity;
}
