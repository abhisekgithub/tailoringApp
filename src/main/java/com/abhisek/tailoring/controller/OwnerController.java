package com.abhisek.tailoring.controller;

import com.abhisek.tailoring.dto.request.AddSkillDto;
import com.abhisek.tailoring.dto.request.AssignSkillDto;
import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.dto.response.CURDResponse;
import com.abhisek.tailoring.dto.response.UserResDto;
import com.abhisek.tailoring.model.ShopOwner;
import com.abhisek.tailoring.model.TailoredSkill;
import com.abhisek.tailoring.service.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/owner")
public class OwnerController {

    @Autowired
    private OwnerService userService;

    @PostMapping("/create")
    public ResponseEntity<CURDResponse> createOwner(@RequestBody CreateUserReqDto owner) {
        ShopOwner user = (ShopOwner) userService.createUser(owner);
        CURDResponse curdResponse = new CURDResponse();
        curdResponse.setMessage("User created successfully");
        curdResponse.setData(UserResDto.fromDb(user));
        return new ResponseEntity<>(curdResponse, HttpStatus.CREATED);
    }

    @PostMapping("/assign-skill")
    public ResponseEntity<Object> assignSkill(@RequestBody AssignSkillDto req){
        userService.assignSkills(req.getWorkerId(), req.getSkillMaps());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/add-skills")
    public ResponseEntity<CURDResponse> addSKills(@RequestBody AddSkillDto redq){
        TailoredSkill skill = userService.addSkill(redq);
        CURDResponse res = new CURDResponse();
        res.setData(skill);
        res.setMessage("Skill got added successfully");
        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

}
