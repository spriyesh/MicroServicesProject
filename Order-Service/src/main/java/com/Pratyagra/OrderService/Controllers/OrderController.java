package com.Pratyagra.OrderService.Controllers;

import com.Pratyagra.OrderService.DTOs.OrderInputDTO;
import com.Pratyagra.OrderService.DTOs.OrderOutputDTO;
import com.Pratyagra.OrderService.Services.OrderService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/orderApi")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService oService){
        this.orderService = oService;
    }
    @PostMapping("/createOrder")
    @CircuitBreaker(name = "OrderBreaker",fallbackMethod = "handleFailure")
    public ResponseEntity<OrderOutputDTO> createOrder(@RequestBody OrderInputDTO orderInput){
        OrderOutputDTO oDTO = orderService.createOrder(orderInput);
        ResponseEntity<OrderOutputDTO>rEntity = null;
        if(oDTO!=null) {
            rEntity = new ResponseEntity<>(oDTO, HttpStatus.CREATED);
        }else{
            rEntity = new ResponseEntity<>(null,HttpStatus.UNPROCESSABLE_ENTITY);
        }
        return rEntity;
    }

    public  ResponseEntity<OrderOutputDTO> handleFailure(OrderInputDTO iDTO,Throwable t){
        OrderOutputDTO oDTO = new OrderOutputDTO();
        oDTO.setOrderId(null);
        oDTO.setOrderLineList(new ArrayList<>());
        oDTO.setMessage("Failed to place your order, due to some internal failure. Kindly Try again in sometime");
        ResponseEntity<OrderOutputDTO>response = new ResponseEntity<>(oDTO,HttpStatus.INTERNAL_SERVER_ERROR);
        return response;
    }
}
