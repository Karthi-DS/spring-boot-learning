package com.karthi.store.dto;

import lombok.Data;

@Data
public class UserProductRequest {
    private Integer user_id;
    private Integer product_id;
    private Integer quantity;
}
