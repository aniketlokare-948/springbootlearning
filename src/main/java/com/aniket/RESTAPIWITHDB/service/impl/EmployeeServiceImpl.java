package com.aniket.RESTAPIWITHDB.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.aniket.RESTAPIWITHDB.*;
import com.aniket.RESTAPIWITHDB.entity.Employee;
import com.aniket.RESTAPIWITHDB.entity.EmployeePassword;
import com.aniket.RESTAPIWITHDB.exception.EmployeeNotFoundException;
import com.aniket.RESTAPIWITHDB.repository.EmployeeRepository;
import com.aniket.RESTAPIWITHDB.service.EmployeeService;


@Service
public class EmployeeServiceImpl implements EmployeeService {

    

    @Autowired
	EmployeeRepository employeeRepository;

 
	 
	@Override
	public String saveEmployees(Employee employee) {
		
		employeeRepository.save(employee);
		
		return "Employee Register Suceessfully";
		
	}

	
	@Override
	public Employee getById(Integer id) {
		
		Optional<Employee> byId = employeeRepository.findById(id);
		
		if(byId.isPresent()) {
			
			Employee employee =byId.get();
			return employee;
		 	
//		   return byId.get();
		}
		
		throw new EmployeeNotFoundException("Employee not found exception with id: "+id);
	}


	@Override
	public List<Employee> getAllEmployee() {
		
		List<Employee> employee = employeeRepository.findAll();
		return employee;
		
//		return employeeRepository.findAll();
		
	}


	@Override
	public String updateEmployees(Integer id, Employee employee) {
		Optional<Employee> byId = employeeRepository.findById(id);
		
		if(byId.isPresent()) {
			Employee dbemp = byId.get();
			dbemp.setAddress(employee.getAddress());
			dbemp.setDep(employee.getDep());
			dbemp.setPassword(employee.getPassword());
			dbemp.setEmail(employee.getEmail());
			dbemp.setSalary(employee.getSalary());
			dbemp.setName(employee.getName());
			
			employeeRepository.save(dbemp);
			
			
			return "Employee Updated Successfully";
			
		}
		throw new EmployeeNotFoundException("Employee not found exception with id: "+id);
	}


	@Override
	public String updatePassword(Integer id, EmployeePassword password) {
		
		Optional<Employee> byId = employeeRepository.findById(id);
		
		 if(byId.isPresent()) {
			 Employee employee = byId.get();
			 employee.setPassword(password.getPassword());
			 employee.setEmail(password.getEmail());
			 employee.setDep(password.getDep());
			 
			 employeeRepository.save(employee);
			 
			 return "Password Update Successfully";
		 }
		
		 throw new EmployeeNotFoundException("Employee not found exception with id: "+id);
	}


	@Override
	public String deleteEmployee(Integer id) {
		boolean existsById = employeeRepository.existsById(id);
		if(existsById==true) {
			employeeRepository.deleteById(id);
			return "Deleted Successfully";
		}
		throw new EmployeeNotFoundException("Employee not found exception with id: "+id);
		
	}


	@Override
	public List<Employee> getByName(String name) {
		List<Employee> employees = employeeRepository.findByName(name);
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundException("Employee Not Found With Name:"+name);
		}
		return employees;
	}


	@Override
	public List<Employee> findBySalaryGreaterThan(Double salary) {
		List<Employee> employees = employeeRepository.findBySalaryGreaterThan(salary);
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundException("Employee Not Found With Salary:"+salary);
		}
		return employees;
	}
	
	
	//Angular data stored in key and value
//	@Override
//	public Map<String, String> deleteEmployee(Integer id) {
//		boolean existsById = employeeRepository.existsById(id);
//		if(existsById==true) {
//			employeeRepository.deleteById(id);
//			Map<String, String> map=new HashMap<String, String>();
//			map.put("message", "Deleted Success");
//			return map;
//		}
//		throw new EmployeeNotFoundException("Employee not found exception with id: "+id);
//		
//	}
	
	

}
