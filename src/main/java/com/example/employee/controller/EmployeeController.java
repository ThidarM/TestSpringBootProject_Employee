package com.example.employee.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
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
	
	//Display Add Employee Form
	@GetMapping("/add")
	public String addShowForm(Model model) {
		List<Department> departments=departmentRepository.getAllDepartments();
		System.out.println("Departments count:"+departments.size());
		model.addAttribute("departments",departments);
		model.addAttribute("employee",new Employee());
		return "add";	
	}
	
	//save Employee
	@PostMapping("/add")
	public String addEmployee(@ModelAttribute("employee")Employee employee) {
		System.out.println("Employee Name: "+employee.getName());
		System.out.println("DOB: "+employee.getDob());
		System.out.println("Position: "+employee.getPosition());
		System.out.println("Department ID: "+employee.getDepartmentId());
		employeeRepository.add(employee);
		return "redirect:/list";
	}
	
	//Display Employee Info
	@GetMapping("/list")
	public String listEmployee(Model model) {
		List<Employee> employees=employeeRepository.getEmployee();
		model.addAttribute("employees",employees);
		return "list";
	}
	
	@GetMapping("/edit/{id}")
	public String editShowForm(@PathVariable int id,Model model) {
		Employee employee=employeeRepository.getEmployeeById(id);
		List<Department> departments=departmentRepository.getAllDepartments();
		model.addAttribute("employee",employee);
		model.addAttribute("departments",departments);
		
		return "edit";
	}
	
	@PostMapping("/edit")
	public String updateEmployee(@ModelAttribute("employee")Employee employee) {
		int result=employeeRepository.updateEmployee(employee);
		System.out.println("Update rows:"+result);
		return "redirect:/list";
		
	}
	
	
	
	
}
