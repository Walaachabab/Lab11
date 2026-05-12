package com.udemycourse.springboot.lab11.Api;

public class ApiException extends RuntimeException{

    public ApiException(String message){
        super(message);
    }

}