package com.aniket.RESTAPIWITHDB.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aniket.RESTAPIWITHDB.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	List<Employee> findByName(String name);
	
	List<Employee> findBySalaryGreaterThan(Double salary);
}
