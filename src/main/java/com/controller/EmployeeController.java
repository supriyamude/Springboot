package com.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.EmployeeDTO;
import com.service.EmployeeService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/employee")
@AllArgsConstructor

public class EmployeeController {

	private EmployeeService employeeService;
	
	@GetMapping("/{id}/{name}")
	public ResponseEntity<String> updatingemployee(@PathVariable("id") long empid,
			@PathVariable("name") String fName){
	String result=employeeService.updateEmployeeById(empid, fName);
	return new ResponseEntity<>(result,HttpStatus.ACCEPTED);
		
	}
	
	@GetMapping("/getEmployee/{id}")
	public ResponseEntity<EmployeeDTO> getEmployeeByID(@PathVariable("id") long employeeId){
		EmployeeDTO employee=employeeService.getEmployeeById(employeeId);
		return new ResponseEntity<>(employee,HttpStatusCode.valueOf(200));
	}
	
	@PostMapping
	public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO emp){
		EmployeeDTO savedEmpl=employeeService.createEmployee(emp);
		return new ResponseEntity<>(savedEmpl, HttpStatusCode.valueOf(200));
	}
	
	@GetMapping
	public ResponseEntity<List<EmployeeDTO>> listOfEmployees(){
		List<EmployeeDTO> employees=employeeService.getAllEmployees();
		return new ResponseEntity<>(employees,HttpStatusCode.valueOf(200));
	}
	
	@PutMapping("{id}")
	public  ResponseEntity<EmployeeDTO> updatingEmployee(@PathVariable("id") long empid,@RequestBody EmployeeDTO emp) {
		EmployeeDTO empdto=employeeService.updateEmployee(empid, emp);
		return ResponseEntity.ok(empdto);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") long id) {
		String info=employeeService.deleteEmployee(id);
		return ResponseEntity.ok(info);
	}
	
	@GetMapping("{salary}")
	public ResponseEntity <List<EmployeeDTO>> getEmployee(@PathVariable("salary") long salary){
		List<EmployeeDTO> emp=employeeService.getEmployeesalary(salary);
		return new ResponseEntity<>(emp,HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("{filed}")
	public ResponseEntity<List<EmployeeDTO>> getEmployeeBySorting(@PathVariable String name){
		List<EmployeeDTO> employee=employeeService.getEmployeeBySortingFiled(name);
		return new ResponseEntity<>(employee,HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("{offset}/{pageSize}")
	public ResponseEntity <Page<EmployeeDTO>> empByPage(@PathVariable int offset,@PathVariable int pageSize){
		Page<EmployeeDTO> e=employeeService.getpageable(offset,pageSize);
		return new ResponseEntity<>(e,HttpStatusCode.valueOf(200));
	}
	
	
}
