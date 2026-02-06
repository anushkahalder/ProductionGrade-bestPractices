package com.springboot.project.DesignExceptionHanlder.Controllers;
import com.springboot.project.DesignExceptionHanlder.DTO.EmployeeDto;
import com.springboot.project.DesignExceptionHanlder.Entities.EmployeeEntity;
import com.springboot.project.DesignExceptionHanlder.Repositories.EmployeeRepository;
import com.springboot.project.DesignExceptionHanlder.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/employees")
public class EmployeeController {


 private final EmployeeService employeeService;

 public EmployeeController(EmployeeService employeeService  ) {
  this.employeeService = employeeService;
 }

 @GetMapping("{employeeId}")
 public ResponseEntity<EmployeeDto> getEmpBasedOnID(@PathVariable Long employeeId) {
  return employeeService.getEmployeeById(employeeId);
//  return employeeRepository.findById(employeeId).orElse(null);
//     return new EmployeeDto(employeeId, "Anushka", "anu@gmail.com", 24, LocalDate.of(2026,1,1), true);
 }

 @GetMapping
 public List<EmployeeDto> getAllEmployee() {
  return employeeService.getAllEmployeeList();
//  return employeeRepository.findAll();
 }

 @PostMapping
 public ResponseEntity<EmployeeDto> createEmployee(@Valid @RequestBody EmployeeDto inputEmployee) {
  return employeeService.createEmployee(inputEmployee);

 }

 @PutMapping("/{employeeId}")
 public ResponseEntity<EmployeeDto> updateEntireEmployee(@RequestBody @Valid EmployeeDto updatedEmployee, @PathVariable Long employeeId){
  return employeeService.updateEntireEmployee(employeeId, updatedEmployee);
 }

 @PatchMapping("/{employeeId}")
 public ResponseEntity<EmployeeDto> updatepartialEmployee(@PathVariable Long employeeId, @RequestBody @Valid Map<String, Object> updatedObj){
  return employeeService.updatepartialEmployee(employeeId, updatedObj);
 }

 @DeleteMapping("/{employeeId}")
 public String deleteEmployeeByID(@PathVariable Long employeeId){
  return employeeService.deleteEmployeeByID(employeeId);
 }


}




