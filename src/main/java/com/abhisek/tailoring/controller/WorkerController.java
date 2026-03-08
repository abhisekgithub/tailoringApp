package com.abhisek.tailoring.controller;

import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.dto.response.CURDResponse;
import com.abhisek.tailoring.dto.response.UserResDto;
import com.abhisek.tailoring.model.ShopOwner;
import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.model.ShopWorker;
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
@RequestMapping("/api/worker")
public class WorkerController {

    @Autowired
    @Qualifier("workerServiceImpl")
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<CURDResponse> createWorker(@RequestBody CreateUserReqDto worker) {
        ShopWorker user = (ShopWorker) userService.createUser(worker);
        CURDResponse curdResponse = new CURDResponse();
        curdResponse.setMessage("User created successfully");
        curdResponse.setData(UserResDto.fromDb(user));
        return new ResponseEntity<>(curdResponse, HttpStatus.CREATED);
    }
}
