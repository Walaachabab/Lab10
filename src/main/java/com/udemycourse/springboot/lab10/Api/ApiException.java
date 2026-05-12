package com.udemycourse.springboot.lab10.Api;




public class ApiException extends RuntimeException{

    public ApiException(String message){
        super(message);
    }

}
