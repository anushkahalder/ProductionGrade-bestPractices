package com.springboot.project.DesignExceptionHanlder.Advices;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ApiResponse<T> {

    private T data;

    private ApiErrors apiErrors;

    @JsonFormat(pattern = "hh:mm:ss dd-mm-yy")
    private LocalDateTime timestamp;


    public ApiResponse(){
        this.timestamp = LocalDateTime.now();
    }
    public ApiResponse(ApiErrors apiErrors) {
        this();
        this.apiErrors = apiErrors;
    }

    public ApiResponse(T data) {
        this();
        this.data = data;
    }
}
