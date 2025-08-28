package com.Pratyagra.ProductService.Services;

import com.Pratyagra.ProductService.DTOs.ProductInputDTO;
import com.Pratyagra.ProductService.DTOs.ProductOutputDTO;
import com.Pratyagra.ProductService.Entities.Product;
import com.Pratyagra.ProductService.Repositories.ProductRepository;
import com.Pratyagra.ProductService.Utilities.MappingUtils;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {
    private final MappingUtils mapper;
    private final ProductRepository repository;
    public ProductService(MappingUtils utils,ProductRepository repository){
        this.mapper = utils;
        this.repository = repository;
    }

    public ProductOutputDTO createNewProduct(ProductInputDTO inputDTO){
        ProductOutputDTO oDto = new ProductOutputDTO();
        Product product = mapper.mapProductInputDTOToProductEntity(inputDTO);
        product.setProductId(UUID.randomUUID().toString());
        if(product!=null){
            try {
                repository.save(product);
            }catch(Exception ex){
                System.out.println(ex.getMessage());
            }
        }
        oDto = mapper.mapProductEntityToProductOutputDTO(product);
        return oDto;
    }

    public ProductOutputDTO getProduct(String productName){
        ProductOutputDTO oDto = new ProductOutputDTO();
        Product pEntity = null;
        if(productName!=null){
            try{
                pEntity = repository.findOneByProductName(productName);
            }catch(Exception ex){
                System.out.println(ex.getMessage());
            }
        }
        oDto = mapper.mapProductEntityToProductOutputDTO(pEntity);
        return oDto;
    }

    public String deleteProduct(String pid){
        try{
            repository.deleteById(pid);
        }catch(Exception ex){
            System.out.println(ex.getMessage());
            return "Some exception occurred in removing the product.";
        }
        return "Successfully deleted the Product";
    }

    public ProductOutputDTO updateProduct(String pid,ProductInputDTO iDto){
        Optional<Product> product = null;
        Product newEntity = null;
        try{
            product = repository.findById(pid);
            newEntity = product.get();
            String pId = newEntity.getProductId();
            newEntity.setProductName(iDto.getProductName());
            newEntity.setProductDescription(iDto.getProductDescription());
            newEntity.setType(iDto.getProductType());
            newEntity.setPrice(iDto.getPrice());
            newEntity.setProductCategory(iDto.getProductCategory());
            repository.save(newEntity);
        }catch(Exception ex){
            System.out.println("Some exception occurred in modifying the product!");
        }
        if(product.isEmpty()){
            return null;
        }
        return mapper.mapProductEntityToProductOutputDTO(newEntity);
    }
}
