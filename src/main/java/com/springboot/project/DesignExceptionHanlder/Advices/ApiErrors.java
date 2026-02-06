package com.springboot.project.DesignExceptionHanlder.Advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.List;


@Data
@Builder
public class ApiErrors {

    HttpStatus status;
    String message;
    List<String> subErrors;
}
