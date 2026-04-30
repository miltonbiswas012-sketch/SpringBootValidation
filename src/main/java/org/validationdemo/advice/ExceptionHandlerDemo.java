package org.validationdemo.advice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.validationdemo.dto.response.UserErrorResponse;
import org.validationdemo.exception.UserNotFoundException;
import org.validationdemo.util.UserUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class ExceptionHandlerDemo {

    @Autowired
    private UserUtil userUtil;

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> getErrorMessage(MethodArgumentNotValidException methodArgumentNotValidException){

        Map<String, String> errorMap = new HashMap<>();

        List<ObjectError> allErrors = methodArgumentNotValidException.getAllErrors();
        List<FieldError> fieldErrors = methodArgumentNotValidException.getFieldErrors();



        BindingResult bindingResult = methodArgumentNotValidException.getBindingResult();
        List<ObjectError> allErrors1 = bindingResult.getAllErrors();
        FieldError fieldError = bindingResult.getFieldError();
        List<FieldError> fieldErrors1 = bindingResult.getFieldErrors();

        //fieldErrors and fieldErrors1 both can be used
        fieldErrors.forEach( error ->
                {
                    errorMap.put(error.getField(), error.getDefaultMessage());
                }
        );
        return errorMap;
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(UserNotFoundException.class)
    public UserErrorResponse getUserError(UserNotFoundException e){
        return userUtil.getErrorDetails(e.getMessage());
    }
}
