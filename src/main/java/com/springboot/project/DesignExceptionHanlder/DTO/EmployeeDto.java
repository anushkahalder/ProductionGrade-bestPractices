package com.springboot.project.DesignExceptionHanlder.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {

    private Long id;

    @NotNull(message = "Name is required")
    private String name;

    @Email(message = "Email should be valid email")
    private String email;

    @Min(value = 18, message = "Age cannot be below 18")
    @Max(value = 80, message = "Age cannot be greater than 80")
    private Integer age;
    private LocalDate dateOfJoining;
    private Boolean isActive;

     
}
