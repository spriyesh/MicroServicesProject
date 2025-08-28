package com.Pratyagra.OrderService.DTOs;

import java.util.ArrayList;
import java.util.List;

public class OrderInputDTO {
    List<OrderLineItemDTO> orderLineItems;

    public List<OrderLineItemDTO> getOrderLineItems() {
        return orderLineItems;
    }

    public void setOrderLineItems(List<OrderLineItemDTO> orderLineItems) {
        this.orderLineItems = orderLineItems;
    }
}
