package com.projects.OrderManagementSystem.customExceptions;

public class InsufficientStockException extends RuntimeException{
    public  InsufficientStockException(String message){
        super((message));
    }
}
