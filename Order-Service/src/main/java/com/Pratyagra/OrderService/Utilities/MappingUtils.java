package com.Pratyagra.OrderService.Utilities;

import com.Pratyagra.OrderService.DTOs.InventoryUpdateRequestDTO;
import com.Pratyagra.OrderService.DTOs.OrderInputDTO;
import com.Pratyagra.OrderService.DTOs.OrderLineItemDTO;
import com.Pratyagra.OrderService.DTOs.OrderOutputDTO;
import com.Pratyagra.OrderService.Entities.Order;
import com.Pratyagra.OrderService.Entities.OrderLineItem;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class MappingUtils {

    public Order mapOrderInputDTOToOrder(OrderInputDTO inputDTO){
        Order order = new Order();
        order.setOrderItems(mapOrderLineItemDTOToOrderLineItem(inputDTO.getOrderLineItems()));
        return order;
    }

    public List<OrderLineItem> mapOrderLineItemDTOToOrderLineItem(List<OrderLineItemDTO> orderLineItems) {
        List<OrderLineItem>olList = orderLineItems.stream().map((ol)->mapEachOrderLineItemDTOToOrderLineItemEntity(ol)).collect(Collectors.toList());
        return olList;
    }

    private OrderLineItem mapEachOrderLineItemDTOToOrderLineItemEntity(OrderLineItemDTO ol) {
        OrderLineItem olEntity = new OrderLineItem();
        olEntity.setPrice(ol.getPrice());
        olEntity.setQuantity(ol.getQuantity());
        olEntity.setItemCode(ol.getItemCode());
        return olEntity;
    }

    public OrderOutputDTO mapOrderEntityToOrderOutputDTO(Order order){
        OrderOutputDTO oDTO = new OrderOutputDTO();
        oDTO.setOrderId(order.getOrderId().toString());
        oDTO.setMessage("Order placed Successfully!");
        oDTO.setOrderLineList(mapOrderLineItemListToOrderLineItemDTOList(order.getOrderItems()));
        return oDTO;
    }

    private List<OrderLineItemDTO> mapOrderLineItemListToOrderLineItemDTOList(List<OrderLineItem>oList) {
        List<OrderLineItemDTO>myList = new ArrayList<>();
        myList = oList.stream().map((orderLineItem)->mapOrderLineItemToOrderLineItemDTO(orderLineItem)).collect(Collectors.toList());
        return myList;
    }

    private OrderLineItemDTO mapOrderLineItemToOrderLineItemDTO(OrderLineItem olItem) {
        OrderLineItemDTO oDTO = new OrderLineItemDTO();
        oDTO.setItemCode(olItem.getItemCode());
        oDTO.setPrice(olItem.getPrice());
        oDTO.setQuantity(olItem.getQuantity());
        return oDTO;
    }

    public InventoryUpdateRequestDTO mapOrderLineItemDTOToInventoryUpdateRequestDTO(OrderLineItemDTO oDTO){
        InventoryUpdateRequestDTO requestDTO = new InventoryUpdateRequestDTO();
        requestDTO.setItemCode(oDTO.getItemCode());
        requestDTO.setQuantity(oDTO.getQuantity());
        return requestDTO;
    }
}
