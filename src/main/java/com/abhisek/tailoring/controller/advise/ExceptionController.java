package com.abhisek.tailoring.controller.advise;

import com.abhisek.tailoring.appExceptions.ProductNotFoundExeption;
import com.abhisek.tailoring.dto.response.CURDResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

@RestControllerAdvice
public class ExceptionController {


    @ExceptionHandler(ProductNotFoundExeption.class)
    public ResponseEntity<CURDResponse> handleProductNotFoundException(ProductNotFoundExeption ex){
        CURDResponse curdResponse = new CURDResponse();
        curdResponse.setMessage(ex.getMessage());
        curdResponse.setStatus(HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(curdResponse);
    }
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<CURDResponse> handleAccessDeniedException(AccessDeniedException ex){
        CURDResponse curdResponse = new CURDResponse();
        curdResponse.setMessage("Access denied: " + ex.getMessage());
        curdResponse.setStatus(HttpStatus.FORBIDDEN);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(curdResponse);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<CURDResponse> generic(Exception ex){
        CURDResponse curdResponse = new CURDResponse();
        curdResponse.setMessage(ex.getMessage());
        curdResponse.setStatus(HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(curdResponse);
    }
}
