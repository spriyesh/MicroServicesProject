package com.Pratyagra.OrderService.DTOs;

public class InventoryUpdateResponseDTO {

    private String itemCode;

    private String message;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
