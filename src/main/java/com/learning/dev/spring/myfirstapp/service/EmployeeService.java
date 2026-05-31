package com.learning.dev.spring.myfirstapp.service;

import java.util.List;

import com.learning.dev.spring.myfirstapp.entity.Employee;


public interface EmployeeService {
	
	Employee saveEmployee(Employee emy);
	
	void updateEmployee(Employee emy);
	
	Employee findById(int id);
	List<Employee> findAll();
	void deleteById(int id);
	void deleteAllEmployee();

}
