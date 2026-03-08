package com.abhisek.tailoring.dto.response;

import com.abhisek.tailoring.model.ShopUser;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private UserResDto userRes;
    private String jwtToken;
}
