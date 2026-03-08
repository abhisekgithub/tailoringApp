package com.abhisek.tailoring.dto.response;

import com.abhisek.tailoring.enums.ProductType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateUpdateProductResDto {
    private String productId;
    private String name;
    private String description;
    private BigDecimal price;
    private ProductType category;
}
