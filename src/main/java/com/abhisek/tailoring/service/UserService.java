package com.abhisek.tailoring.service;

import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.enums.UserType;
import com.abhisek.tailoring.model.ShopCustomer;
import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.repository.CustomerUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

public interface UserService {
    default String getUserId() {
        return UUID.randomUUID().toString();
    }
    public ShopUser createUser(CreateUserReqDto userRequest);
}
