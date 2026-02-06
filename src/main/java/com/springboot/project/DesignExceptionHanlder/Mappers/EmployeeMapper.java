package com.springboot.project.DesignExceptionHanlder.Mappers;

import com.springboot.project.DesignExceptionHanlder.DTO.EmployeeDto;
import com.springboot.project.DesignExceptionHanlder.Entities.EmployeeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EmployeeMapper {
    EmployeeDto toDTo(EmployeeEntity employeeEntity);

    EmployeeEntity toEntity(EmployeeDto employeeDto);
}
