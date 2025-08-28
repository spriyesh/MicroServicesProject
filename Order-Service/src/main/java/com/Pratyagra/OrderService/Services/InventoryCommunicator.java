package com.Pratyagra.OrderService.Services;

import com.Pratyagra.OrderService.DTOs.*;
import com.Pratyagra.OrderService.Utilities.MappingUtils;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class InventoryCommunicator {
    private final WebClient.Builder webClientBuilder;

    public InventoryCommunicator(WebClient.Builder webClientBuilder){
        this.webClientBuilder = webClientBuilder;
    }

    public List<OrderLineItemDTO> getAvailableOrderLineItems(List<InventoryGetRequestDTO> inventoryRequestList,
                                                             OrderInputDTO oIDto,List<OrderLineItemDTO>updatedOrderLineItemList){
        Mono<Set<InventoryGetResponseDTO>> orderServiceResponseList = webClientBuilder.build().post()
                .uri("http://inventoryservice/inventoryApi/isAvailable")
                .bodyValue(inventoryRequestList)
                .retrieve()
                .bodyToFlux(InventoryGetResponseDTO.class)
                .collect(Collectors.toSet());
        Set<InventoryGetResponseDTO>responseSet= orderServiceResponseList.block();
        Map<String, BigDecimal> responseMap = new HashMap<>();
        for(InventoryGetResponseDTO response:responseSet){
            responseMap.put(response.getItemCode(),response.getQuantity());
        }
        for(OrderLineItemDTO iDTO:oIDto.getOrderLineItems()){
            BigDecimal qtyUserWants = iDTO.getQuantity();
            BigDecimal qtyAvailable = responseMap.getOrDefault(iDTO.getItemCode(), BigDecimal.valueOf(0));
            if(qtyUserWants.compareTo(qtyAvailable)>0){
                responseMap.remove(iDTO.getItemCode());
                continue;
            }
            OrderLineItemDTO updated= new OrderLineItemDTO();
            updated.setItemCode(iDTO.getItemCode());
            updated.setQuantity(qtyAvailable.subtract(qtyUserWants));
            updatedOrderLineItemList.add(updated);
        }
        List<OrderLineItemDTO> filteredOrderLineItems = new ArrayList<>();
        for(OrderLineItemDTO oiDTO:oIDto.getOrderLineItems()){
            if(responseMap.containsKey(oiDTO.getItemCode())){
                filteredOrderLineItems.add(oiDTO);
            }
        }
        return filteredOrderLineItems;
    }

    public List<InventoryUpdateResponseDTO>signalUpdateForInventoryService(List<OrderLineItemDTO>orderLineItemDTOList,
                                                                           MappingUtils mapper){
        List<InventoryUpdateRequestDTO>requestList = orderLineItemDTOList.
                stream().map(mapper::mapOrderLineItemDTOToInventoryUpdateRequestDTO).toList();
        Mono<List<InventoryUpdateResponseDTO>>updateResponses = webClientBuilder.build().post()
                .uri("http://inventoryservice/inventoryApi/updateInventory").bodyValue(requestList).retrieve()
                .bodyToFlux(InventoryUpdateResponseDTO.class).collect(Collectors.toList());
        List<InventoryUpdateResponseDTO>updateResponseList = updateResponses.block();
        return updateResponseList;
    }
}
