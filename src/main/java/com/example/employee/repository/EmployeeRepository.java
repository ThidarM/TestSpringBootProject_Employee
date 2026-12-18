package com.example.employee.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.employee.entities.Employee;

@Repository
public class EmployeeRepository {
	
	private final JdbcTemplate jdbcTemplate;
	
	public EmployeeRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate=jdbcTemplate;
	}
	
	public int add(Employee employee) {
		String sql = "insert into employee(name,dob,position,department_id)\r\n" + "values(?,?,?,?)";
		
		return jdbcTemplate.update(sql,
				employee.getName(),
				employee.getDob(),
				employee.getPosition(),
				employee.getDepartmentId()
				);
		//return 0;
	}

}
