package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.entity.Employee;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

List<Employee> findBysalaryGreaterThan(long salary);


//
//@Modifying
//@Transactional
//@Query("update employees e set e.salary=500000")
//void updateSalaryToAll();

@Modifying
@Transactional
@Query( value="select *  from employees e where e.salary>=:salary",nativeQuery=true)
List<Employee> getrichEmployee(long salary);

List<Employee> salaryGreaterThan(long salary);
}


