package com.divesh.service;

import java.util.List;

import com.divesh.entities.Department;
import com.divesh.entities.Student;

public interface DepartmentService 
{
	public abstract String addDepartment(Department department);
	public abstract Department getDepartmentById(Integer id);
	public abstract List<Department> getDepartmentByName(String name);
	public abstract List<Department> getAllDepartment();
	public abstract String modifyDepartment(Department department);
	public abstract String eraseDepartment(Integer id);
}
