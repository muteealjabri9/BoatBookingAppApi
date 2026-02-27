package com.muteealjabri.boatbookingapi.exceptions;

import com.muteealjabri.boatbookingapi.response.BaseResponse;
import org.apache.catalina.User;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionAdviser {

    @ExceptionHandler(EmailAlreadyRegistered.class)
    public BaseResponse<?> handleEmailRegistered(EmailAlreadyRegistered ex){
        return new BaseResponse<>(
          ex.getMessage()
          ,false,
          null
        );
    }

    @ExceptionHandler(UserNotFoundException.class)
    public BaseResponse<?> handleUserNotFound(UserNotFoundException ex){
        return new BaseResponse<>(
                ex.getMessage()
                ,false,
                null
        );
    }

    @ExceptionHandler(Exception.class)
    public BaseResponse<?> handleGeneral(Exception ex) {

        return new BaseResponse<>(

                ex.getMessage(),
                false,
                null
        );
    }
}
