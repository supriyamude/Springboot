package com.service.impl;

import java.awt.print.Pageable;
import java.lang.module.ResolutionException;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.dto.EmployeeDTO;
import com.entity.Employee;
import com.exception.ResourceNotFoundException;
import com.mapper.EmployeeMapper;
import com.repository.EmployeeRepository;
import com.service.EmployeeService;

import lombok.AllArgsConstructor;

@Service
@EntityScan(basePackages = "com.repository")
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository employeerepo;

	@Override
	public EmployeeDTO createEmployee(EmployeeDTO empDTO) {
		Employee emp = EmployeeMapper.mapEntityToDTO(empDTO);
		Employee savedEmp = employeerepo.save(emp);
		EmployeeDTO savedEmpDto = EmployeeMapper.mapDtoToEntity(savedEmp);
		return savedEmpDto;
	}

	@Override
	public EmployeeDTO getEmployeeById(long id) {
		Employee emp=findEmpById(id);
		EmployeeDTO employeefound=EmployeeMapper.mapDtoToEntity(emp);
		return employeefound;
	}

	@Override
	public List<EmployeeDTO> getAllEmployees() {
		List<Employee> employeeList=employeerepo.findAll();
		return employeeList.stream().map((e) ->
		EmployeeMapper.mapDtoToEntity(e))
				.toList();
	}

	@Override
	public String updateEmployeeById(long id,String name) {
		Employee emp=findEmpById(id);
		if(emp==null) {
			return "Employee doesnot Exists";
		}
		else {
			emp.setFirstName(name);
			Employee employee=employeerepo.save(emp);
			return "updated employee details";
		}
	}
	
	public Employee findEmpById(Long id) {
		Employee emp=employeerepo.findById(id)
				.orElseThrow( () ->new ResolutionException("Employee is not exist by given Employee id :" + id));
	return emp;
	}

	@Override
	public EmployeeDTO updateEmployee(Long id, EmployeeDTO empdto) {
		Employee emplo=findEmpById(id);
		if(emplo!=null) {
			emplo.setFirstName(empdto.getFirstName());
			emplo.setLastName(empdto.getLastName());
			emplo.setEmailId(empdto.getEmailId());
		}
		return EmployeeMapper.mapDtoToEntity(emplo);
	}

	@Override
	public String deleteEmployee(Long id) {
		Employee emp=findEmpById(id);
		employeerepo.deleteById(id);
		return "Deleted Employee";
	}

	@Override
	public List<EmployeeDTO> getEmployeesalary(long sal) {
		List<Employee> salarygreater=employeerepo.findBysalaryGreaterThan(sal);
		
		if(salarygreater.size()<=0) {
			throw new ResourceNotFoundException("requested salary salary");
		}
		return salarygreater.stream().map((a)->EmployeeMapper.mapDtoToEntity(a)).toList();
	}
	
	
	
	public List<EmployeeDTO> getEmployeeBySortingFiled(String field){
		List<Employee> listof=employeerepo.findAll(Sort.by(Direction.DESC,field));
		return listof.stream().map((a)->EmployeeMapper.mapDtoToEntity(a)).toList();
	}
	
	public Page<EmployeeDTO> getpageable(int offset,int pageSize){
		Page<Employee> emppp=employeerepo.findAll(PageRequest.of(offset, pageSize));
		Page<EmployeeDTO> enter=emppp.map(a->EmployeeMapper.mapDtoToEntity(a));
		return enter;
	}

	@Override
	public List<EmployeeDTO> getEmployeeHighSalary(long salary) {
			// TODO Auto-generated method stub
		List<Employee> emp=employeerepo.salaryGreaterThan(salary);
		return emp.stream().map(a->EmployeeMapper.mapDtoToEntity(a)).toList();
	}
}
