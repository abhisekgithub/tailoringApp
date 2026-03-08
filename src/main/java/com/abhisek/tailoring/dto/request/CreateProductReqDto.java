package com.abhisek.tailoring.dto.request;

import com.abhisek.tailoring.enums.ProductType;
import com.abhisek.tailoring.model.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class CreateProductReqDto {
    private String name;
    private String description;
    private BigDecimal price;
    private ProductType category;


    public Product mapToDb(Product product){
        product.setName(this.getName());
        product.setDescription(this.getDescription());
        product.setPrice(this.getPrice());
        product.setCategory(this.getCategory());
        return product;
    }
}
