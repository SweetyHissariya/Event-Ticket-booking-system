package com.example.ticketbooking.exception;

public class EventNotExistException extends  RuntimeException{
    public EventNotExistException(){
        super("Event does not exist");
    }
    public EventNotExistException (String message){
        super(message);
    }
}
