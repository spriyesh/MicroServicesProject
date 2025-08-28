package com.Pratyagra.OrderService.Services;

import com.Pratyagra.OrderService.DTOs.*;
import com.Pratyagra.OrderService.Entities.Order;
import com.Pratyagra.OrderService.Repositories.OrderRepository;
import com.Pratyagra.OrderService.Utilities.MappingUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final MappingUtils mappingUtils;
    private final OrderRepository orderRepository;

    private final InventoryCommunicator invCommunicator;
    public OrderService(MappingUtils mUtil,OrderRepository orderRepository,InventoryCommunicator invCommunicator){
        this.mappingUtils = mUtil;
        this.orderRepository = orderRepository;
        this.invCommunicator = invCommunicator;
    }
    public OrderOutputDTO createOrder(OrderInputDTO oIDto){
        List<InventoryGetRequestDTO> inventoryRequestList = oIDto.getOrderLineItems().stream().map((dto)->
        new InventoryGetRequestDTO(dto.getItemCode())).collect(Collectors.toList());
        List<OrderLineItemDTO>updatedOrderLineItems = new ArrayList<>();
        List<OrderLineItemDTO>filteredOrderLineItems = invCommunicator.
                getAvailableOrderLineItems(inventoryRequestList,oIDto,updatedOrderLineItems);

        oIDto.setOrderLineItems(filteredOrderLineItems);
        Order order = mappingUtils.mapOrderInputDTOToOrder(oIDto);
        if(order.getOrderItems().size()==0){
            return null;
        }
        try{
            orderRepository.save(order);
        }catch(Exception e){
            System.out.println("Exception occured while saving entity!");
        }
        invCommunicator.signalUpdateForInventoryService(updatedOrderLineItems,mappingUtils);
        OrderOutputDTO outputDTO = mappingUtils.mapOrderEntityToOrderOutputDTO(order);
        return outputDTO;
    }
}
