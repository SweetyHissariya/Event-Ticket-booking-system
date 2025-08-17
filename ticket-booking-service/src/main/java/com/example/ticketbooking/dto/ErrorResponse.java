package com.example.ticketbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {

    private LocalDateTime timestamp;
    private String message;
    private int status;
  //  private String error;


    /*public ErrorResponse(LocalDateTime localDateTime, int status, String message, String error){
         this.timestamp=localDateTime;
         this.message=message;
         this.status=status;
         this.error=error;
    }*/
}
