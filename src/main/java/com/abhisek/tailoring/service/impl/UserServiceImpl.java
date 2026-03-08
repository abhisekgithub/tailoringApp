package com.abhisek.tailoring.service.impl;

import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.enums.UserType;
import com.abhisek.tailoring.model.ShopCustomer;
import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.repository.CustomerUserRepository;
import com.abhisek.tailoring.repository.ShopUserRepository;
import com.abhisek.tailoring.service.UserService;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@NoArgsConstructor
@Service
@Getter
public abstract class UserServiceImpl implements UserService {
    protected UserType userType;
    protected  PasswordEncoder passwordEncoder;
    protected ShopUserRepository shopUserRepository;

    public UserServiceImpl(PasswordEncoder passwordEncoder, ShopUserRepository shopUserRepository) {
        this.passwordEncoder = passwordEncoder;
        this.shopUserRepository = shopUserRepository;
    }


}
