package com.Pratyagra.ProductService.Controllers;

import com.Pratyagra.ProductService.DTOs.ProductInputDTO;
import com.Pratyagra.ProductService.DTOs.ProductOutputDTO;
import com.Pratyagra.ProductService.Entities.Product;
import com.Pratyagra.ProductService.Services.ProductService;
import jakarta.websocket.server.PathParam;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/productApi")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    @PostMapping("/createProduct")
    public ResponseEntity<ProductOutputDTO>createProduct(@RequestBody ProductInputDTO product){
        ProductOutputDTO oDto = productService.createNewProduct(product);
        ResponseEntity<ProductOutputDTO>response = null;
        if(oDto!=null) {
            response  =new ResponseEntity<>(oDto, HttpStatus.OK);
        }else{
            response = new ResponseEntity<>(null,HttpStatus.UNPROCESSABLE_ENTITY);
        }
        return response;
    }

    @GetMapping("/getProduct/{productName}")
    public ResponseEntity<ProductOutputDTO>getProduct(@PathVariable("productName")String productName){
        ProductOutputDTO oDto = productService.getProduct(productName);
        ResponseEntity<ProductOutputDTO> response = null;
        if(oDto!=null) {
            response = new ResponseEntity<>(oDto, HttpStatus.OK);
        }else{
            response = new ResponseEntity<>(null,HttpStatus.UNPROCESSABLE_ENTITY);
        }
        return response;
    }

    @DeleteMapping("/deleteProduct/{pId}")
    public ResponseEntity<String>deleteProduct(@PathVariable("pId")String productId){
        String message = "";
        String messageOp = productService.deleteProduct(productId);
        ResponseEntity<String>response = new ResponseEntity<>(messageOp,HttpStatus.OK);
        return response;
    }

    @PostMapping("/updateProduct/{pId}")
    public ResponseEntity<ProductOutputDTO>updateProduct(@PathVariable("pId")String productId,@RequestBody ProductInputDTO iDto){
        ProductOutputDTO oDto = productService.updateProduct(productId,iDto);
        ResponseEntity<ProductOutputDTO> response = null;
        if(oDto!=null) {
             response = new ResponseEntity<>(oDto, HttpStatus.OK);
        }else{
             response = new ResponseEntity<>(null,HttpStatus.UNPROCESSABLE_ENTITY);
        }
        return response;
    }
}
