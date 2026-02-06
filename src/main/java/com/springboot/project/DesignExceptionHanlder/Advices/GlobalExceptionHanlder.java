package com.springboot.project.DesignExceptionHanlder.Advices;


import com.springboot.project.DesignExceptionHanlder.Exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;


@RestControllerAdvice
public class GlobalExceptionHanlder {
    private ResponseEntity<ApiResponse<?>> methodResponseBuilder(ApiErrors apiErrors) {
        return new ResponseEntity<>(new ApiResponse<>(apiErrors),apiErrors.getStatus());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFoundException ex){
//        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
        ApiErrors apiErrors = ApiErrors.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(ex.getMessage())
                .build();
        return methodResponseBuilder(apiErrors);
//        return new ResponseEntity<>(apiErrors, HttpStatus.NOT_FOUND);
    }



    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>>  internalServerError(Exception e){
        ApiErrors apiErrors = ApiErrors.builder()
                .message(e.getMessage())
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .build();

        return methodResponseBuilder(apiErrors);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>>  internalServerError(MethodArgumentNotValidException e){

       List<String> errors =  e.getBindingResult()
                .getAllErrors()
                .stream()
                .map(err -> err.getDefaultMessage())
                .collect(Collectors.toList());


        ApiErrors apiErrors = ApiErrors.builder()
                .message("Input Validation Error")
                .subErrors(errors)
                .status(HttpStatus.BAD_REQUEST)
                .build();

        return methodResponseBuilder(apiErrors);
    }
}
