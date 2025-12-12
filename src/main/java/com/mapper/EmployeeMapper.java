package com.mapper;

import com.dto.EmployeeDTO;
import com.entity.Employee;

public class EmployeeMapper {

	
	public static EmployeeDTO mapDtoToEntity(Employee employee) {
		return new EmployeeDTO(
				employee.getId(),
				employee.getFirstName(),
				employee.getLastName(),
				employee.getEmailId(),
				employee.getSalary()
				);				
	}
	
	public static Employee mapEntityToDTO(EmployeeDTO employeeDTO) {
		return new Employee(
				employeeDTO.getId(),
				employeeDTO.getFirstName(),
				employeeDTO.getLastName(),
				employeeDTO.getEmailId(),
				employeeDTO.getSalary()
				);
	}
}
