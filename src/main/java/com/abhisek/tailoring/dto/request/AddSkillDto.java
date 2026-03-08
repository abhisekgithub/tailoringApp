package com.abhisek.tailoring.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddSkillDto {
    private String skillName;
    private String productId;
}
