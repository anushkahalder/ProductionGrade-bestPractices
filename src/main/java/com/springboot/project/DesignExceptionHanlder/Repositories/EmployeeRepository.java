package com.springboot.project.DesignExceptionHanlder.Repositories;


import com.springboot.project.DesignExceptionHanlder.Entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

}
