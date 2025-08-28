package com.Pratyagra.OrderService.Entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name="ORDER_LINE_TABLE",uniqueConstraints = {@UniqueConstraint(name="product_line_uc",columnNames = {"itemCode","orderLineId"})},
indexes = {@Index(name="OL_Index",columnList = "itemCode,orderlineId")})

public class OrderLineItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID orderLineId;
    private String itemCode;
    private BigDecimal price;
    private BigDecimal quantity;


    @ManyToOne
    @Transient
    private Order order;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }
}
