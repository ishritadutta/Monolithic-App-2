package com.projects.OrderManagementSystem.mapper;

import com.projects.OrderManagementSystem.dto.OrderRequest;
import com.projects.OrderManagementSystem.dto.OrderResponse;
import com.projects.OrderManagementSystem.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring",uses=OrderItemMapper.class)
public interface OrderMapper{

    @Mapping(target="orderId",source="id")
    @Mapping(target="customerName",source="customer.name")
    @Mapping(target="responseList",source="orderItems")
    @Mapping(target="status",source="orderStatus")
    OrderResponse orderToOrderResponse (Order order);

    @Mapping(source="customerId",target="customer.id")
    @Mapping(source="orderItemList",target="orderItems")
    Order orderRequestToOrder(OrderRequest orderRequest);

}
