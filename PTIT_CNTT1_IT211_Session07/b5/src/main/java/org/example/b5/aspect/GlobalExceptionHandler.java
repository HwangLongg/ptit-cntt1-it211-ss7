package org.example.b5.aspect;

import org.example.b5.exception.HighRiskException;
import org.example.b5.exception.InvalidAddressException;
import org.example.b5.exception.InvalidAmountException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value = HighRiskException.class)
    public ResponseEntity<?> handleHighRiskException(HighRiskException ex) {
        Map<String , String> map=new HashMap<>();
        map.put("status","400");
        map.put("message",ex.getMessage());
        return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(value = InvalidAddressException.class)
    public ResponseEntity<?> handleInvalidAddressException(InvalidAddressException ex) {
        Map<String , String> map=new HashMap<>();
        map.put("status","400");
        map.put("message",ex.getMessage());
        return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(value = InvalidAmountException.class)
    public ResponseEntity<?> handleInvalidAmountException(InvalidAmountException ex) {
        Map<String , String> map=new HashMap<>();
        map.put("status","400");
        map.put("message",ex.getMessage());
        return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
    }
}
