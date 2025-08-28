package com.Pratyagra.OrderService.Entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "ORDER_TABLE",uniqueConstraints = {@UniqueConstraint(name = "Order_UK",columnNames = {"orderId"})},
        indexes={@Index(name = "Order_Index",columnList="orderId")})
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID orderId;
    @OneToMany(cascade=CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(referencedColumnName = "orderId")
    private List<OrderLineItem> orderLineItems;

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", orderItems=" + orderLineItems +
                '}';
    }

    public UUID getOrderId() {
        return orderId;
    }

    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }

    public List<OrderLineItem> getOrderItems() {
        return orderLineItems;
    }

    public void setOrderItems(List<OrderLineItem> orderItems) {
        if(this.orderLineItems==null){
            this.orderLineItems = new ArrayList<>();
        }
        orderItems.forEach((oi)->this.orderLineItems.add(oi));
    }

}
