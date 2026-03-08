package com.abhisek.tailoring.controller;

import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.dto.response.CURDResponse;
import com.abhisek.tailoring.dto.response.UserResDto;
import com.abhisek.tailoring.model.ShopCustomer;
import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer")

public class CustomerController {

    @Autowired
    @Qualifier("customerServiceImpl")
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<CURDResponse> createCustomer(@RequestBody CreateUserReqDto customer) {
        ShopCustomer user = (ShopCustomer) userService.createUser(customer);
        CURDResponse response = new CURDResponse();
        response.setData(UserResDto.fromDb(user));
        response.setMessage("Customer created successfully");
        response.setStatus(HttpStatus.CREATED);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
