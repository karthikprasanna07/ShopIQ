package com.shopiq.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class CartResponse {
    private Long cartId;
    private List<CartItemResponse> items;
    private Double totalAmount;     // sum of all subtotals
    private Integer totalItems;     // total number of items
}