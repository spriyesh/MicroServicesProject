package com.Pratyagra.InventoryService.Services;

import com.Pratyagra.InventoryService.DTOs.*;
import com.Pratyagra.InventoryService.Entities.InventoryEntity;
import com.Pratyagra.InventoryService.Repositories.InventoryRepository;
import com.Pratyagra.InventoryService.Utilities.MappingUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class InventoryService {
    private final InventoryRepository iRepo;
    public final MappingUtils mapper;
    public InventoryService(InventoryRepository repo,MappingUtils mapper){
        this.iRepo = repo;
        this.mapper = mapper;
    }


    public Boolean isAvailable(String itemCode){
        Optional<InventoryEntity> iOpt =  iRepo.isItemAvailable(itemCode);
        if(iOpt.isEmpty()){
            return false;
        }
        return true;
    }

    public InventoryOutputDTO saveEntityInInventory(InventoryInputDTO iDTO){
        InventoryEntity ie = mapper.mapInventoryInputDTOToInventoryEntity(iDTO);
        try{
            iRepo.save(ie);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return mapper.mapInventoryEntityToInventoryOutputDTO(ie);

    }

    public Set<OrderGetResponseDTO> areProductsAvailable(List<OrderGetRequestDTO> orderRequests){
        List<String>itemCodes = orderRequests.stream().map(OrderGetRequestDTO::getItemCode).collect(Collectors.toList());
        Set<InventoryEntity> invEList= new HashSet<>();
        try{
            invEList = iRepo.findByItemCodeIn(itemCodes);
        }catch(Exception ex){
            System.out.println("Exception Occurred during checking inventory for available items");
        }
        Set<OrderGetResponseDTO>responseSet = invEList.stream().map(mapper::mapInventoryEntityToOrderResponseDTO)
                .collect(Collectors.toSet());
        return responseSet;
    }

    public List<OrderUpdateResponseDTO> updateInventory(List<OrderUpdateRequestDTO> orderUpdateRequests){
        List<OrderUpdateResponseDTO>responseList = new ArrayList<>();
        for(OrderUpdateRequestDTO updateRequest:orderUpdateRequests){
            OrderUpdateResponseDTO response = new OrderUpdateResponseDTO();
            try{
                if(updateRequest.getQuantity().intValue()<=0) {
                    iRepo.deleteInventoryEntity(updateRequest.getItemCode());
                }else{
                    iRepo.updateInventory(updateRequest.getItemCode(), updateRequest.getQuantity());
                }
                response.setItemCode(updateRequest.getItemCode());
                response.setUpdateMessage("Updated Successfully!");
            }catch(Exception ex){
                response.setItemCode(updateRequest.getItemCode());
                response.setUpdateMessage("Failed to update!--"+ex.getMessage());
            }
            responseList.add(response);
        }
        return responseList;
    }
}
