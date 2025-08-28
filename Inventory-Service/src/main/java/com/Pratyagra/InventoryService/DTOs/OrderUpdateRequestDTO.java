package com.Pratyagra.InventoryService.DTOs;

import java.math.BigDecimal;

public class OrderUpdateRequestDTO {
    private String itemCode;
    private BigDecimal quantity;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }
}
