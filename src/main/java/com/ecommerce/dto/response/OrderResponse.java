package com.ecommerce.dto.response;

import com.ecommerce.model.CartItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private String orderId;
    private String userId;
    private List<CartItem> items;
    private double totalAmount;
    private String status;
    private LocalDateTime orderedAt;
}
