package com.projects.OrderManagementSystem.service;


import com.projects.OrderManagementSystem.customExceptions.*;
import com.projects.OrderManagementSystem.dto.OrderItemRequest;
import com.projects.OrderManagementSystem.dto.OrderRequest;
import com.projects.OrderManagementSystem.dto.OrderResponse;
import com.projects.OrderManagementSystem.mapper.OrderMapper;
import com.projects.OrderManagementSystem.model.*;
import com.projects.OrderManagementSystem.repo.CustomerRepository;
import com.projects.OrderManagementSystem.repo.OrderRepository;
import com.projects.OrderManagementSystem.repo.ProductRepository;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    ProductRepository productRepository;
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    OrderMapper om;

   // OrderMapper om = Mappers.getMapper(OrderMapper.class);

    @Transactional
    public ResponseEntity<OrderResponse> createOrder(OrderRequest orderRequest){

        //Create Order Object and Convert OrderRequestDTO to Order
        Order order = om.orderRequestToOrder(orderRequest);

        System.out.println("order"+orderRequest.getCustomerId());
        //Fetch Customer
        Customer customer = customerRepository.findById(orderRequest.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        //Set Customer in Order
        order.setCustomer(customer);

        //Set Basic fields in Order
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus(OrderStatus.CREATED);

        //Initializing total
        long total=0;

        //Validate order items are not empty
        if(order.getOrderItems().isEmpty()){
            throw new InvalidRequestException("No order items is listed, please add valid items before processing orders");
        }

        //Looping each order items
        for(OrderItem orderItem : order.getOrderItems()){

            //Storing product id got from OrderItem Request
            int productId=orderItem.getProduct().getId();

            //Fetch product
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new ProductNotFoundException("No Product Found"));

            //Validate stock
            if(product.getStock()<orderItem.getQuantity()){
                throw new InsufficientStockException("Insufficient products");
            }

            //Set product in order item
            orderItem.setProduct(product);

            //Set price in order item for the corresponding order item
            orderItem.setPrice(product.getPrice());

            //Validate quantity
            if(orderItem.getQuantity()<=0){
                throw new InvalidRequestException("Quantity must be greater than 0");
            }

            //Calculating sub total
            long subTotal = orderItem.getPrice() * orderItem.getQuantity();

            //Incrementing total
            total += subTotal;

            //Reducing stock in products
            product.setStock(product.getStock()-orderItem.getQuantity());

            //Set order in order item,
            //this will save the order id in foreign key column order id of order item table
            orderItem.setOrder(order);
        }

        //Set total price in Order
        order.setTotalPrice(total);

        //Saving Order is DB
        Order savedOrder = orderRepository.save(order);

        return new ResponseEntity<>(om.orderToOrderResponse(savedOrder), HttpStatus.CREATED);

    }

    public ResponseEntity<OrderResponse> getOrderById(int id){

        //Fetch Order by Id
        Order order = orderRepository.findById(id).orElseThrow(()
                ->new OrderNotFoundException("Order not found"));

        //Map the order to Order Response
        OrderResponse response = om.orderToOrderResponse(order);

        return new ResponseEntity<>(response,HttpStatus.OK);


    }

    public ResponseEntity<List<OrderResponse>> getAllOrder(){

        //Fetch all orders
        List<Order> orders = orderRepository.findAll();

        //Map the orders to order response using the single item mapper and stream
        List<OrderResponse> responseList = orders.stream()
                .map(om::orderToOrderResponse).toList();

        return new ResponseEntity<>(responseList,HttpStatus.OK);
    }

    public ResponseEntity<?> cancelOrder(int id){

        //Fetch Order
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found"));

        //Validate order status
        if(order.getOrderStatus()==OrderStatus.CANCELLED){
            throw new InvalidRequestException("Order is already Cancelled");
        } else if (order.getOrderStatus()==OrderStatus.DELIVERED) {
            throw new InvalidRequestException("Order is already Delivered, Order cannot be cancelled now");
        }

        //Update order status
        order.setOrderStatus(OrderStatus.CANCELLED);

        //Restore stock
        List<OrderItem> orderItems = order.getOrderItems();

        for(OrderItem orderItem:orderItems){
//            int prod_Id=orderItem.getProduct().getId();
//            Product product = productRepository.findById(prod_Id).orElseThrow(() ->
//                    new RuntimeException("Product Not found"));
            Product product = orderItem.getProduct();
            long stockUpdated= orderItem.getQuantity()+product.getStock();
            product.setStock(stockUpdated);
        }

        //Save order
        orderRepository.save(order);

        return new ResponseEntity<>(HttpStatus.OK);
    }

}
