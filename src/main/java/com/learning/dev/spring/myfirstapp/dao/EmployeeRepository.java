package com.learning.dev.spring.myfirstapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.dev.spring.myfirstapp.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
}
