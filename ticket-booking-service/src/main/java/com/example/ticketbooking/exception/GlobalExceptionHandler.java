package com.example.ticketbooking.exception;


import com.example.ticketbooking.dto.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(SeatsNotAvailableException.class)
    public ResponseEntity<ErrorResponse> seatsNotAvailableException(SeatsNotAvailableException ex){
        ErrorResponse  errorResponse= new ErrorResponse(LocalDateTime.now(), ex.getMessage(),HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    //EventNotExistException

    @ExceptionHandler(EventNotExistException.class)
    public ResponseEntity<ErrorResponse> eventNotExistExceptionHandler(EventNotExistException ex){
        ErrorResponse  errorResponse= new ErrorResponse(LocalDateTime.now(), ex.getMessage(),HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }



}
