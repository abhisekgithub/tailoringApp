package com.abhisek.tailoring.dto.response;

import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.security.service.AppUserDetails;
import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class UserResDto {
    private String userId;
    private String name;
    private String email;
    private String phone;
    private String role;

    public static UserResDto fromDb(ShopUser user){
        return UserResDto.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole().name())
                .build();
    }
    public static UserResDto fromPrincipal(AppUserDetails user){
        return UserResDto.fromDb(user.getUser());
    }
}
