package com.example.employee.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.employee.entities.Department;

@Repository
public class DepartmentRepository {
	
	private final JdbcTemplate jdbcTemplate;
	
	public DepartmentRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate=jdbcTemplate;
	}
	
	public List<Department> getAllDepartments(){
		String sql="select * from department";
		
		return jdbcTemplate.query(sql, (rs,rowNm)->{
				Department dept=new Department();
				dept.setId(rs.getInt("id"));
				dept.setName(rs.getString("name"));
				dept.setDescription(rs.getString("description"));
				return dept;
		});
		
	}

}
