package com.abhisek.tailoring.controller;

import com.abhisek.tailoring.dto.request.LoginRequest;
import com.abhisek.tailoring.dto.response.CURDResponse;
import com.abhisek.tailoring.dto.response.LoginResponse;
import com.abhisek.tailoring.dto.response.UserResDto;
import com.abhisek.tailoring.model.ShopUser;
import com.abhisek.tailoring.security.service.AppUserDetails;
import com.abhisek.tailoring.security.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<CURDResponse> login(@RequestBody LoginRequest req){
        CURDResponse curdResponse = new CURDResponse();
        
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUserName(),
                    req.getPassword()));
            if(authentication.isAuthenticated()){
                List<String> roles = authentication.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList();
                String token = jwtUtil.generateToken(req.getUserName(), roles);
                AppUserDetails user = (AppUserDetails) authentication.getPrincipal();

                curdResponse.setMessage("User logged in successfully");
                LoginResponse loginResponse = LoginResponse.builder()
                        .userRes(UserResDto.fromPrincipal(user))
                        .jwtToken(token)
                        .build();
                curdResponse.setData(loginResponse);
                curdResponse.setStatus(HttpStatus.ACCEPTED);

            }else{
                throw new AuthenticationException("User is not authenticated") {};
            }
        } catch (AuthenticationException e) {
            curdResponse.setMessage("Authentication failed: Invalid username or password");
            curdResponse.setStatus(HttpStatus.UNAUTHORIZED);
            curdResponse.setData(null);
            return new ResponseEntity<>(curdResponse, HttpStatus.UNAUTHORIZED);
        }
        
        return new ResponseEntity<>(curdResponse,HttpStatus.ACCEPTED);
    }
}
