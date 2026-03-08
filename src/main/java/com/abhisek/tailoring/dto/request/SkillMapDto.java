package com.abhisek.tailoring.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class SkillMapDto {
    private Long skillId;
    private BigDecimal baseRate;
}
