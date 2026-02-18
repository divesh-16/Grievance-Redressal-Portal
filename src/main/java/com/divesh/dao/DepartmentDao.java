package com.divesh.dao;

import java.util.List;

import com.divesh.entities.Department;

public interface DepartmentDao 
{
	public abstract String saveDepartment(Department department);
	public abstract Department fetchDepartmentById(Integer id);
	public abstract List<Department> fetchDepartmentByName(String name);
	public abstract List<Department> fetchAll();
	public abstract String modify(Department department);
	public abstract String erase(Integer id);
}
