package com.example.ticketbooking.exception;

public class SeatsNotAvailableException extends  RuntimeException{

    public SeatsNotAvailableException(){
        super("Sorry !Seat is not available for this event");
    }

    public SeatsNotAvailableException(String message){
        super(message);
    }
}
