package com.divesh.dao;

import java.util.List;

import com.divesh.entities.Employee;

public interface EmployeeDao 
{
	public abstract String saveEmployee(Employee employee);
	public abstract Employee fetchEmployeeById(Integer id);
	public abstract List<Employee> fetchEmployeeByName(String name);
	public abstract List<Employee> fetchEmployeeByDeptId(Integer deptId);
	public abstract List<Employee> fetchEmployeeByAddress(String address);
	public abstract List<Employee> fetchAll();
	public abstract String modify(Employee employee);
	public abstract String erase(Integer id);
	public abstract Employee fetchEmployeeByIdPassword(Integer id, String password);
	public abstract Employee fetchEmployeeByEmailPassword(String email, String password);
}
