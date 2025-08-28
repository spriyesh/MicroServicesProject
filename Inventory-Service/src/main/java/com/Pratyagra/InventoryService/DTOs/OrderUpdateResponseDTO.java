package com.Pratyagra.InventoryService.DTOs;

public class OrderUpdateResponseDTO {
    private String itemCode;
    private String updateMessage;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getUpdateMessage() {
        return updateMessage;
    }

    public void setUpdateMessage(String updateMessage) {
        this.updateMessage = updateMessage;
    }
}
