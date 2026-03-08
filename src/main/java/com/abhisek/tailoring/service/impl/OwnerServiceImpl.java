package com.abhisek.tailoring.service.impl;

import com.abhisek.tailoring.appExceptions.NoSkillProvidedException;
import com.abhisek.tailoring.appExceptions.ProductNotFoundExeption;
import com.abhisek.tailoring.dto.request.AddSkillDto;
import com.abhisek.tailoring.dto.request.CreateUserReqDto;
import com.abhisek.tailoring.dto.request.SkillMapDto;
import com.abhisek.tailoring.enums.UserType;
import com.abhisek.tailoring.model.*;
import com.abhisek.tailoring.repository.ProductRepository;
import com.abhisek.tailoring.repository.ShopUserRepository;
import com.abhisek.tailoring.repository.TailoredSkillRepo;
import com.abhisek.tailoring.repository.WorkerUserRepository;
import com.abhisek.tailoring.security.service.AppUserDetails;
import com.abhisek.tailoring.service.OwnerService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Getter
@Setter
public class OwnerServiceImpl extends UserServiceImpl implements OwnerService {
    @Autowired
    private TailoredSkillRepo tailoredSkillRepo;

    @Autowired
    WorkerUserRepository workerUserRepository;

    @Autowired
    ProductRepository productRepository;

    public OwnerServiceImpl(PasswordEncoder passwordEncoder, WorkerUserRepository workerUserRepository) {
        passwordEncoder = passwordEncoder;
        workerUserRepository = workerUserRepository;
        this.userType = UserType.OWNER;
    }
    @Transactional
    public ShopWorker createUser(CreateUserReqDto userRequest) {
        ShopWorker user = ShopWorker.builder()
                .email(userRequest.getEmail())
                .name(userRequest.getName())
                .phone(userRequest.getPhone())
                .password(passwordEncoder.encode(userRequest.getPassword()))
                .userId(getUserId())
                .role(this.getUserType())
                .build();
        workerUserRepository.save(user);
        return user;
    }

    @Transactional
    public void assignSkills(String workerId, List<SkillMapDto> skillMap){
            ShopWorker shopWorker = workerUserRepository.findByUserId(workerId)
                    .orElseThrow(()->new UsernameNotFoundException("Worker does not exist"));
            if(Objects.isNull(skillMap) || skillMap.isEmpty()){
                throw new NoSkillProvidedException();
            }
            List<Long> skillIds = skillMap.stream()
                    .map(i->i.getSkillId()).toList();
            List<TailoredSkill> skills = tailoredSkillRepo.findAllById(skillIds);
            shopWorker.setSkills(skills);
            workerUserRepository.save(shopWorker);


    }

    @Override
    public TailoredSkill addSkill(AddSkillDto req) {
        Product product = productRepository.findByProductId(req.getProductId())
                .orElseThrow(()-> new ProductNotFoundExeption("Product is not valid"));
        TailoredSkill tailoredSkill = TailoredSkill.builder()
                .addedBy((ShopOwner) AppUserDetails.getCurrentLoggedinUser())
                .isActive(true)
                .name(req.getSkillName())
                .relatedProduct(product)
                .build();
        tailoredSkillRepo.save(tailoredSkill);
        return tailoredSkill;
    }

}
