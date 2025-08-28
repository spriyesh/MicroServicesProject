package com.Pratyagra.InventoryService.Utilities;

import com.Pratyagra.InventoryService.DTOs.InventoryInputDTO;
import com.Pratyagra.InventoryService.DTOs.InventoryOutputDTO;
import com.Pratyagra.InventoryService.DTOs.OrderGetResponseDTO;
import com.Pratyagra.InventoryService.Entities.InventoryEntity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MappingUtils {

    public InventoryEntity mapInventoryInputDTOToInventoryEntity(InventoryInputDTO iDTO){
        InventoryEntity ie = new InventoryEntity();
        if(iDTO==null){
            return ie;
        }
        ie.setQuantity(iDTO.getQuantity()!=null?iDTO.getQuantity(): BigDecimal.valueOf(0));
        ie.setItemCode(iDTO.getItemCode()!=null?iDTO.getItemCode(): "");
        return ie;
    }

    public InventoryOutputDTO mapInventoryEntityToInventoryOutputDTO(InventoryEntity ie) {
        InventoryOutputDTO oDTO = new InventoryOutputDTO();
        if(ie==null){
            return oDTO;
        }
        oDTO.setQuantity(ie.getQuantity()!=null?ie.getQuantity(): BigDecimal.valueOf(0));
        oDTO.setInventoryId(ie.getInventoryId()!=null?ie.getInventoryId().toString():"");
        oDTO.setItemCode(ie.getItemCode()!=null?ie.getItemCode():"");
        return oDTO;
    }

    public OrderGetResponseDTO mapInventoryEntityToOrderResponseDTO(InventoryEntity ie){
        OrderGetResponseDTO oDTO = new OrderGetResponseDTO();
        oDTO.setItemCode(ie.getItemCode());
        oDTO.setQuantity(ie.getQuantity());
        return oDTO;
    }
}
