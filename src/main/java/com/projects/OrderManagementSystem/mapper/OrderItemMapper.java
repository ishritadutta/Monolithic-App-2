package com.projects.OrderManagementSystem.mapper;

import com.projects.OrderManagementSystem.dto.OrderItemRequest;
import com.projects.OrderManagementSystem.dto.OrderItemResponse;
import com.projects.OrderManagementSystem.model.OrderItem;
import com.projects.OrderManagementSystem.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    // @Mapping(target = "productName",source="product.name")
    @Mapping(target = "subTotal", source =".",qualifiedByName = "subTotalValue")
    @Mapping(target = "productName", source="product",qualifiedByName = "prodName")
    OrderItemResponse OrderItemToOrderItemResponse(OrderItem orderItem);


    @Named(value = "subTotalValue")
    static long calculateSubTotal(OrderItem orderItem){return orderItem.getPrice()*orderItem.getQuantity();
    }

    @Named(value="prodName")
    static String productNameMapping(Product product){
        return product.getName();
    }

    @Mapping(source="productId",target="product.id")
    OrderItem OrderItemRequestToOrderItem(OrderItemRequest orderItemRequest);
}
