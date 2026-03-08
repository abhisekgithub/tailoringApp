package com.abhisek.tailoring.service.impl;

import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.enums.UserType;
import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.model.ShopWorker;
import com.abhisek.tailoring.repository.ShopUserRepository;
import com.abhisek.tailoring.repository.WorkerUserRepository;
import com.abhisek.tailoring.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class WorkerServiceImpl extends UserServiceImpl {
    public WorkerServiceImpl(PasswordEncoder passwordEncoder, ShopUserRepository customerUserRepository) {
        super(passwordEncoder, customerUserRepository);
        userType = UserType.WORKER;
    }
    @Transactional
    public ShopUser createUser(CreateUserReqDto userRequest) {
        ShopUser user = ShopWorker.builder()
                .email(userRequest.getEmail())
                .name(userRequest.getName())
                .phone(userRequest.getPhone())
                .password(passwordEncoder.encode(userRequest.getPassword()))
                .userId(getUserId())
                .role(this.getUserType())
                .build();
        shopUserRepository.save(user);
        return user;
    }

}
