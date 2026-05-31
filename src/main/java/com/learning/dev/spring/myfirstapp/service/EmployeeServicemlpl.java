package com.learning.dev.spring.myfirstapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.dev.spring.myfirstapp.dao.EmployeeRepository;
import com.learning.dev.spring.myfirstapp.entity.Employee;

import tools.jackson.databind.json.JsonMapper;

@Service
public class EmployeeServicemlpl implements EmployeeService{
	
	private EmployeeRepository employeeRepository;
	private JsonMapper  jsonMapper;
	
	@Autowired
	public EmployeeServicemlpl(EmployeeRepository employeeRepository, JsonMapper jsonMapper) {
		
		this.employeeRepository = employeeRepository;
		this.jsonMapper = jsonMapper;
	}
	    @Override
	    public Employee saveEmployee(Employee emy) {
	        return employeeRepository.save(emy);
	    }

	    @Override
	    public void updateEmployee(Employee emy) {
	        employeeRepository.save(emy);
	    }

	    @Override
	    public Employee findById(int id) {
	        return employeeRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Did not find Employee id - " + id));
	    }

	    @Override
	    public List<Employee> findAll() {
	        return employeeRepository.findAll();
	    }

	    @Override
	    public void deleteById(int id) {
	        employeeRepository.deleteById(id);
	    }

	    @Override
	    public void deleteAllEmployee() {
	        employeeRepository.deleteAll();
	    }
	}
