package com.learning.dev.spring.myfirstapp.rest;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.learning.dev.spring.myfirstapp.entity.Employee;
import com.learning.dev.spring.myfirstapp.service.EmployeeService;



@Controller
@RequestMapping("employee")
public class EmloyeeController {
	
	private EmployeeService employeeService;

	public EmloyeeController(EmployeeService theemp) {
		
		employeeService = theemp;
	}
	
	@GetMapping("/list-employee")
	public String ListofEmployee(Model themodel) {
		
		List<Employee> theEmployy = employeeService.findAll();
		
		themodel.addAttribute("employee", theEmployy);
		
		//themodel.addAttribute("employee", theEmployy);
		
		return "employee/list-employee";
	}

}
