package com.abhisek.tailoring.service;

import com.abhisek.tailoring.dto.request.AddSkillDto;
import com.abhisek.tailoring.dto.request.SkillMapDto;
import com.abhisek.tailoring.model.TailoredSkill;

import java.util.List;

public interface OwnerService extends UserService{
    public void assignSkills(String workerId, List<SkillMapDto> skillMap);

    TailoredSkill addSkill(AddSkillDto redq);
}
