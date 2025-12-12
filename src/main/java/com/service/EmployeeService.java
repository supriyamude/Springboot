package com.service;

import com.dto.EmployeeDTO;
import java.util.*;

import org.hibernate.query.Page;

public interface EmployeeService {

	
	EmployeeDTO createEmployee(EmployeeDTO empDTO);
	
	EmployeeDTO getEmployeeById(long id);
	
	List<EmployeeDTO> getAllEmployees();
	
	String updateEmployeeById(long id,String firstname);
	
	EmployeeDTO updateEmployee(Long id,EmployeeDTO empdto);
	
	String deleteEmployee(Long id);
	
	List<EmployeeDTO> getEmployeesalary(long sal);
	
	List<EmployeeDTO> getEmployeeBySortingFiled(String name);

	org.springframework.data.domain.Page<EmployeeDTO> getpageable(int offset, int pageSize);
	
	List<EmployeeDTO> getEmployeeHighSalary(long salary);
}
