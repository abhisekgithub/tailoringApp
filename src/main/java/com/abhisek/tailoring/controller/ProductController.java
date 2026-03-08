package com.abhisek.tailoring.controller;

import com.abhisek.tailoring.dto.request.CreateProductReqDto;
import com.abhisek.tailoring.dto.request.UpdateProductReqDto;
import com.abhisek.tailoring.dto.response.CreateUpdateProductResDto;
import com.abhisek.tailoring.model.Product;
import com.abhisek.tailoring.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private IProductService productService;

    @PostMapping("/")
    public ResponseEntity<CreateUpdateProductResDto> createProduct(@RequestBody CreateProductReqDto product) {

        Product dbProduct = productService.createProduct(product);
        CreateUpdateProductResDto productResDto = Product.toDto(dbProduct);
        return new ResponseEntity<>(productResDto, HttpStatus.CREATED);
    }
    @PutMapping("/{productId}")
    public ResponseEntity<CreateUpdateProductResDto> update(@RequestBody UpdateProductReqDto product, @PathVariable String productId){

        Product dbProduct = productService.updateProduct(product, productId);
        CreateUpdateProductResDto productResDto = Product.toDto(dbProduct);
        return new ResponseEntity<>(productResDto, HttpStatus.OK);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@RequestParam String productId){
        productService.deleteProduct(productId);
        return new ResponseEntity<>("Product deleted successfully", HttpStatus.OK);
    }
}
