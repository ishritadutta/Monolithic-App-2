package com.projects.OrderManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {

    int orderId;
    String customerName;
    String status;
    long totalPrice;
    LocalDateTime orderDate;
    List<OrderItemResponse> responseList;

}
