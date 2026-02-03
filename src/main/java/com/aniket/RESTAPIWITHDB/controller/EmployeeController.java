package com.aniket.RESTAPIWITHDB.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aniket.RESTAPIWITHDB.entity.Employee;
import com.aniket.RESTAPIWITHDB.entity.EmployeePassword;
import com.aniket.RESTAPIWITHDB.service.EmployeeService;

import jakarta.websocket.server.PathParam;


@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	
	
	@PostMapping("/save")
	public ResponseEntity<String> saveEmployees(@RequestBody Employee employee)
	{
		String msg=employeeService.saveEmployees(employee);
		
		return new ResponseEntity<String>(msg,HttpStatus.CREATED);
	}
	
	
	

	@GetMapping("/byId/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Integer id) {
		
		Employee employee = employeeService.getById(id);
		
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
	
	
	
	@GetMapping("/all")
	public ResponseEntity<List<Employee>> getAll() {
		
		List<Employee> allEmployee = employeeService.getAllEmployee();
		
		return new ResponseEntity<List<Employee>>(allEmployee,HttpStatus.OK);
		
		
	}
	
	//want to update Whole Employee
	@PutMapping("/update/{id}")
	public ResponseEntity<String> update(@PathVariable Integer id,@RequestBody Employee employee) {
		String msg = employeeService.updateEmployees(id, employee);
		
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	//Update only some fields
	@PatchMapping("/passwordupdate/{id}")
	public ResponseEntity<String> updatePassword(@PathVariable Integer id,@RequestBody EmployeePassword password)
	
	{
		
		 String updatePassword = employeeService.updatePassword(id, password);
		
		return new ResponseEntity<String>(updatePassword,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public  ResponseEntity<String> delete(@PathVariable Integer id) {
		String msg = employeeService.deleteEmployee(id);
		
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
//************Custom Method API*****
	//1
	@GetMapping("/byName")
	 public ResponseEntity<List<Employee>> getName(@RequestParam String name) {
		 List<Employee> byName = employeeService.getByName(name);
		 
		 return new ResponseEntity<List<Employee>>(byName,HttpStatus.OK);
	 }
	
	//2
	@GetMapping("/bysalarygt/{salary}")
	public ResponseEntity<List<Employee>> getBySalaryGt(@PathVariable Double salary) {
		List<Employee> bySalaryGreaterThan = employeeService.findBySalaryGreaterThan(salary);
		
		return new ResponseEntity<List<Employee>>(bySalaryGreaterThan,HttpStatus.OK);
	}
	 
	
	
	 
}
