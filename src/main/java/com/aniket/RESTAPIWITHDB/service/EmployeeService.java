package com.aniket.RESTAPIWITHDB.service;

import java.util.List;
import java.util.Map;

import com.aniket.RESTAPIWITHDB.entity.Employee;
import com.aniket.RESTAPIWITHDB.entity.EmployeePassword;

public interface EmployeeService {

	 public abstract String saveEmployees(Employee employee);
	 
	 Employee getById(Integer id);
	 
	 List<Employee> getAllEmployee();
	 
	 String updateEmployees(Integer id,Employee employee);
	
	 String updatePassword(Integer id, EmployeePassword password);
	 
	 String deleteEmployee(Integer id);
	 
//	 Map<String, String> deleteEmployee(Integer id);
	 
	 List<Employee> getByName(String name);
	 
	 List<Employee> findBySalaryGreaterThan(Double salary);
	 
	  
}
