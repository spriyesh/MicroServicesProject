package com.Pratyagra.ProductService.Utilities;

import com.Pratyagra.ProductService.DTOs.ProductInputDTO;
import com.Pratyagra.ProductService.DTOs.ProductOutputDTO;
import com.Pratyagra.ProductService.Entities.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MappingUtils {

    public ProductOutputDTO mapProductEntityToProductOutputDTO(Product iDto){
        ProductOutputDTO oDto = new ProductOutputDTO();
        if(iDto==null){
            return oDto;
        }
        oDto.setPrice(iDto.getPrice()!=null?iDto.getPrice():new BigDecimal(0));
        oDto.setProductCategory(iDto.getProductCategory()!=null?iDto.getProductCategory():"General");
        oDto.setProductDescription(iDto.getProductDescription()!=null?iDto.getProductDescription():"");
        oDto.setProductName(iDto.getProductName()!=null?iDto.getProductName():"Product");
        oDto.setProductType(iDto.getType()!=null?iDto.getType():"");
        return oDto;
    }

    public Product mapProductInputDTOToProductEntity(ProductInputDTO dto){
        Product product = new Product();
        if(dto==null){
            return product;
        }
        product.setPrice(dto.getPrice()!=null?dto.getPrice():new BigDecimal(0));
        product.setProductCategory(dto.getProductCategory()!=null?dto.getProductCategory():"Product");
        product.setProductDescription(dto.getProductDescription()!=null?dto.getProductDescription():"");
        product.setProductName(dto.getProductName()!=null?dto.getProductName():"Product");
        product.setType(dto.getProductType()!=null?dto.getProductType():"");
        return product;
    }

}
