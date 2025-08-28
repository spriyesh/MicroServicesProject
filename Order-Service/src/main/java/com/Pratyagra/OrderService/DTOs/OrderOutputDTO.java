package com.Pratyagra.OrderService.DTOs;

import java.util.ArrayList;
import java.util.List;

public class OrderOutputDTO {
    private String orderId;
    private List<OrderLineItemDTO> orderLineList;

    private String message;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public List<OrderLineItemDTO> getOrderLineList() {
        return orderLineList;
    }

    public void setOrderLineList(List<OrderLineItemDTO> orderLineList) {
        if(this.orderLineList==null){
            this.orderLineList = new ArrayList<>();
        }
        for(OrderLineItemDTO otemp:orderLineList){
            this.orderLineList.add(otemp);
        }
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
