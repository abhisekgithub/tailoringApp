package com.abhisek.tailoring.dto.request;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserReqDto {
    private String name;
    private String email;
    private String phone;
    private String password;
}
