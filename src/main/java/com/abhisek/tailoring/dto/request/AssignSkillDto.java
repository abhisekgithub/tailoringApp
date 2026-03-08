package com.abhisek.tailoring.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class AssignSkillDto {
    private String workerId;
    private List<SkillMapDto> skillMaps;
}
