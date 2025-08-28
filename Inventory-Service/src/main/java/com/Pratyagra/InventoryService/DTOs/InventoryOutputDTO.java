package com.Pratyagra.InventoryService.DTOs;

import java.math.BigDecimal;
import java.util.UUID;

public class InventoryOutputDTO {
    private BigDecimal quantity;
    private String itemCode;
    private String inventoryId;

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(String inventoryId) {
        this.inventoryId = inventoryId;
    }
}
