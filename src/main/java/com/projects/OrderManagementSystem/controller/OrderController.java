package com.projects.OrderManagementSystem.controller;

import com.projects.OrderManagementSystem.dto.OrderRequest;
import com.projects.OrderManagementSystem.dto.OrderResponse;
import com.projects.OrderManagementSystem.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/new")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest orderRequest){
            return orderService.createOrder(orderRequest);
    }

    @GetMapping("/all")
    public ResponseEntity<List<OrderResponse>> getAll(){
        return  orderService.getAllOrder();
    }

    @GetMapping("/get/{Id}")
    public ResponseEntity<OrderResponse> getById(@PathVariable int Id){
        return orderService.getOrderById(Id);
    }

    @PutMapping("/cancel/{Id}")
    public ResponseEntity<?> cancelOrder(@PathVariable int Id){
        return orderService.cancelOrder(Id);
    }

}
