package com.abhisek.tailoring.dto.request;

import com.abhisek.tailoring.model.Product;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class UpdateProductReqDto extends CreateProductReqDto {
    @NotBlank(message = "Product ID is required")
    private String productId;



    @Override
    public Product mapToDb(Product product){
        Product productDb = super.mapToDb(product);
        

        return productDb;
    }
}
