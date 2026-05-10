package com.projects.OrderManagementSystem.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {

    @NotNull(message="customer Id must not be null")
    Integer customerId;
    @NotEmpty(message="order items must not be empty")
    @Valid
    List<OrderItemRequest> orderItemList;
}
