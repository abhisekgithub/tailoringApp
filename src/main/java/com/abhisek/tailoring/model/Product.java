package com.abhisek.tailoring.model;

import com.abhisek.tailoring.dto.request.CreateProductReqDto;
import com.abhisek.tailoring.dto.response.CreateUpdateProductResDto;
import com.abhisek.tailoring.enums.ProductType;
import com.abhisek.tailoring.seqgenerator.CustomSequenceGenerated;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@NoArgsConstructor
@Table(name = "products")
public class Product extends BaseEntity {
    
    @Id
    @CustomSequenceGenerated(sequenceName = "products_seq", prefix = "PRD-", format = "%06d")
    private String shopProductId;

    private String productId;
    @Column(unique = true, nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String description;

    @Column(unique = false, nullable = false)
    private BigDecimal price;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private ProductType category;

    public static CreateUpdateProductResDto toDto(Product product){
         CreateUpdateProductResDto createUpdateProductResDto = CreateUpdateProductResDto.builder().
                productId(product.productId).
                name(product.name).
                description(product.description).
                price(product.price).
                category(product.category).
                build();
         return createUpdateProductResDto;
    }

    public static Product toProduct(CreateProductReqDto createProductReqDto){
        Product dbProduct = Product.builder()
                .name(createProductReqDto.getName())
                .description(createProductReqDto.getDescription())
                .price(createProductReqDto.getPrice())
                .productId(UUID.randomUUID().toString())
                .category(createProductReqDto.getCategory())
                .build();

        return dbProduct;
    }
}

