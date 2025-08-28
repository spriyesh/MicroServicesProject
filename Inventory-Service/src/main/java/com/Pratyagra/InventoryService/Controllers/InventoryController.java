package com.Pratyagra.InventoryService.Controllers;

import com.Pratyagra.InventoryService.DTOs.*;
import com.Pratyagra.InventoryService.Services.InventoryService;
import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/inventoryApi")
public class InventoryController {

    private final InventoryService iService;

    public InventoryController(InventoryService service){
        this.iService = service;
    }
    @GetMapping("/isAvailable/{itemCode}")
    public boolean isAvailable(@PathVariable("itemCode") String itemCode){
       return iService.isAvailable(itemCode);
    }


    @PostMapping("/addToInventory")
    public ResponseEntity<InventoryOutputDTO>saveItemInInventory(@RequestBody InventoryInputDTO iee ){
         InventoryOutputDTO oDTO = iService.saveEntityInInventory(iee);
         ResponseEntity<InventoryOutputDTO> response = null;
         if(oDTO!=null) {
             response = new ResponseEntity<>(oDTO, HttpStatus.CREATED);
         }else{
             response = new ResponseEntity<>(null,HttpStatus.UNPROCESSABLE_ENTITY);
         }
         return response;
    }

    @PostMapping("/isAvailable")
    public Set<OrderGetResponseDTO> areAvailable(@RequestBody List<OrderGetRequestDTO> orderRequests){
        return iService.areProductsAvailable(orderRequests);
    }

    @PostMapping("/updateInventory")
    public ResponseEntity<List<OrderUpdateResponseDTO>> updateInventory(@RequestBody List<OrderUpdateRequestDTO> orderRequests){
        List<OrderUpdateResponseDTO> updateList = iService.updateInventory(orderRequests);
        ResponseEntity<List<OrderUpdateResponseDTO>> response = null;
        if(updateList!=null) {
             response = new ResponseEntity<>(updateList, HttpStatus.OK);
        }else{
            response = new ResponseEntity<>(null,HttpStatus.UNPROCESSABLE_ENTITY);
        }
        return response;
    }


}
