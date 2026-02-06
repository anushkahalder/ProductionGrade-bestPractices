package com.springboot.project.DesignExceptionHanlder.Service;

import com.springboot.project.DesignExceptionHanlder.DTO.EmployeeDto;
import com.springboot.project.DesignExceptionHanlder.Entities.EmployeeEntity;
import com.springboot.project.DesignExceptionHanlder.Exceptions.ResourceNotFoundException;
import com.springboot.project.DesignExceptionHanlder.Mappers.EmployeeMapper;
import com.springboot.project.DesignExceptionHanlder.Repositories.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;


@Service
public class EmployeeService {


    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    private boolean employeeExists(Long id){
        boolean exists = employeeRepository.existsById(id);
        if(!exists){
            throw new ResourceNotFoundException("The Employee does not exist with Id:" + id);
        }
        return true;
    }

    public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper){
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }
    public ResponseEntity<EmployeeDto> getEmployeeById(Long employeeId) {

       EmployeeEntity entity =  employeeRepository.findById(employeeId).
               orElseThrow(() ->new ResourceNotFoundException( "Employee Not Found"));

       return ResponseEntity.ok(employeeMapper.toDTo(entity)) ;
    }


    public List<EmployeeDto> getAllEmployeeList() {
        List<EmployeeEntity> employeeList = employeeRepository.findAll();
        return employeeList.stream().map(employeeMapper::toDTo).toList();
//        return employeeRepository.findAll();
    }

    public ResponseEntity<EmployeeDto> createEmployee(EmployeeDto inputEmployee) {
        EmployeeEntity newEntity = employeeRepository.save(employeeMapper.toEntity(inputEmployee));
        return new ResponseEntity<>(employeeMapper.toDTo(newEntity),HttpStatus.CREATED) ;
    }

    public ResponseEntity<EmployeeDto> updateEntireEmployee(Long employeeId, EmployeeDto updatedEmployee) {
            employeeExists(employeeId);
            EmployeeEntity entity = employeeMapper.toEntity(updatedEmployee);
            entity.setId(employeeId);
            EmployeeEntity savedEmployee = employeeRepository.save(entity);

        return ResponseEntity.ok(employeeMapper.toDTo(savedEmployee)) ;
    }

    public String deleteEmployeeByID(Long employeeId) {
      if(employeeExists(employeeId)){
          employeeRepository.deleteById(employeeId);
      }
        return "Deleted successfully : " + employeeId;

    }

    public ResponseEntity<EmployeeDto> updatepartialEmployee(Long employeeId, Map<String, Object> updates) {
        employeeExists(employeeId);
        EmployeeEntity toUpdateEntity = employeeRepository.findById(employeeId).get();
        updates.forEach((key, value) -> {

            Field fieldToBeUpdated = ReflectionUtils.findField(toUpdateEntity.getClass(), key);
            System.out.println("filed to be updated : " + fieldToBeUpdated);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, toUpdateEntity, value);
        });

        return ResponseEntity.ok( employeeMapper.toDTo(employeeRepository.save(toUpdateEntity)));
    }
}
