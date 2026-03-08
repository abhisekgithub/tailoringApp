package com.abhisek.tailoring.service.impl;

import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.enums.UserType;
import com.abhisek.tailoring.model.ShopCustomer;
import com.abhisek.tailoring.model.ShopOwner;
import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.repository.CustomerUserRepository;
import com.abhisek.tailoring.repository.ShopUserRepository;
import com.abhisek.tailoring.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerServiceImpl extends UserServiceImpl {
    public CustomerServiceImpl(PasswordEncoder passwordEncoder, ShopUserRepository customerUserRepository) {
        super(passwordEncoder, customerUserRepository);
        userType = UserType.CUSTOMER;
    }
    @Transactional
    public ShopUser createUser(CreateUserReqDto userRequest) {
        ShopUser user = ShopCustomer.builder()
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
