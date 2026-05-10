package com.projects.OrderManagementSystem.globalExceptionHandler;

import com.projects.OrderManagementSystem.customExceptions.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    ErrorResponse er = new ErrorResponse();
    ErrorValidationResponse evr = new ErrorValidationResponse();

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException
            (ResourceNotFoundException exp, HttpServletRequest req) {
        er.setTimestamp(LocalDateTime.now());
        er.setStatus(HttpStatus.NOT_FOUND.value());
        er.setError(HttpStatus.NOT_FOUND.name());
        er.setMessage("Employee not found, please try with a valid employee id");
        er.setPath(req.getRequestURI());
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientStockException
            (InsufficientStockException exp, HttpServletRequest req) {
        er.setTimestamp(LocalDateTime.now());
        er.setStatus(HttpStatus.BAD_REQUEST.value());
        er.setError(HttpStatus.BAD_REQUEST.name());
        er.setMessage("Entered stocks are insufficient");
        er.setPath(req.getRequestURI());
        return new ResponseEntity<>(er, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException
            (ProductNotFoundException exp, HttpServletRequest req) {
        er.setTimestamp(LocalDateTime.now());
        er.setStatus(HttpStatus.NOT_FOUND.value());
        er.setError(HttpStatus.NOT_FOUND.name());
        er.setMessage("Product not found, please try with a valid product id");
        er.setPath(req.getRequestURI());
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException
            (OrderNotFoundException exp, HttpServletRequest req) {
        er.setTimestamp(LocalDateTime.now());
        er.setStatus(HttpStatus.NOT_FOUND.value());
        er.setError(HttpStatus.NOT_FOUND.name());
        er.setMessage("Order not found, please try with a valid order id");
        er.setPath(req.getRequestURI());
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorResponse> handleInvalidRequestException
            (InvalidRequestException exp, HttpServletRequest req) {
        er.setTimestamp(LocalDateTime.now());
        er.setStatus(HttpStatus.BAD_REQUEST.value());
        er.setError(HttpStatus.BAD_REQUEST.name());
        er.setMessage(exp.getMessage());
        er.setPath(req.getRequestURI());
        return new ResponseEntity<>(er, HttpStatus.BAD_REQUEST);
    }

//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> handleInvalidRequestException
//            (Exception exp, HttpServletRequest req) {
//        er.setTimestamp(LocalDateTime.now());
//        er.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
//        er.setError(HttpStatus.INTERNAL_SERVER_ERROR.name());
//        er.setMessage(exp.getMessage());
//        er.setPath(req.getRequestURI());
//        return new ResponseEntity<>(er, HttpStatus.INTERNAL_SERVER_ERROR);
//    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorValidationResponse> handleMethodArgumentValidationForFieldErrorsException(MethodArgumentNotValidException exp,HttpServletRequest req){
        Map<String, List<String>> erMap = new HashMap<>();
        for(FieldError error : exp.getBindingResult().getFieldErrors()){
            //  erMap.put(error.getField(),error.getDefaultMessage());
            erMap.computeIfAbsent(error.getField(),k -> new ArrayList<>())
                    .add(error.getDefaultMessage());
        }
        evr.setTimestamp(LocalDateTime.now());
        evr.setStatus(HttpStatus.BAD_REQUEST.value());
        evr.setMessage("Validation violated, please send valid data");
        evr.setPath(req.getRequestURI());
        evr.setErrors(erMap);
        return new ResponseEntity<>(evr,HttpStatus.BAD_REQUEST);
    }

}
