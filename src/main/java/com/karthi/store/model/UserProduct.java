package com.karthi.store.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "userproducts")
@Data
public class UserProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    private Integer cost;

    @PrePersist
    public void beforeCreate(){
        cost = quantity* product.getPrice();
    }
}
