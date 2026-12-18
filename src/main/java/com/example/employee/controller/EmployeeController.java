package com.example.employee.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.employee.entities.Department;
import com.example.employee.entities.Employee;
import com.example.employee.repository.DepartmentRepository;
import com.example.employee.repository.EmployeeRepository;

@Controller
public class EmployeeController {
	public final EmployeeRepository employeeRepository;
	public final DepartmentRepository departmentRepository;
	
	public EmployeeController(EmployeeRepository employeeRepository,DepartmentRepository departmentRepository) {
		this.employeeRepository=employeeRepository;
		this.departmentRepository=departmentRepository;
	}
	
	@GetMapping("/add")
	public String addShowForm(Model model) {
		List<Department> departments=departmentRepository.getAllDepartments();
		System.out.println("Departments count:"+departments.size());
		model.addAttribute("departments",departments);
		model.addAttribute("employee",new Employee());
		return "add";	
	}
	@PostMapping("/add")
	public String addEmployee() {
		Employee employee=new Employee();
		employeeRepository.add(employee);
		return "redirect:/add";
	}
	
	
	
	
	
	
}
