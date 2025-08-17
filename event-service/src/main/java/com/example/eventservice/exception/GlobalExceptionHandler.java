package com.example.eventservice.exception;


import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityException(DataIntegrityViolationException ex){
        String message="Blank Field value violation";

        if(ex.getCause()!=null && ex.getCause().getMessage()!=null){
            String causeMes=ex.getCause().getMessage();
            if(causeMes.contains("eventName")){
                message="Event Name is blank";
            }else if(causeMes.contains("venue")){
                message="Venue is blank";
            }
        }
        return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
    }
}
