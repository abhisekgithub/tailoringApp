package com.abhisek.tailoring.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CURDResponse {
    private String message;
    private HttpStatus status;
    private Object data;
    private Map<String, ?> errors;
}
