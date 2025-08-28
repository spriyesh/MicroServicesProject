package com.Pratyagra.OrderService.DTOs;

public class InventoryGetRequestDTO {
    private String itemCode;

    public InventoryGetRequestDTO(String itemCode){
        this.itemCode = itemCode;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }
}
