package com.divesh.service;

import java.util.List;

import com.divesh.entities.Department;
import com.divesh.entities.Employee;

public interface EmployeeService 
{
	public abstract String addEmployee(Employee employee);
	public abstract Employee getEmployeeById(Integer id);
	public abstract List<Employee> getEmployeeByName(String name);
	public abstract List<Employee> getEmployeeByDeptId(Integer deptId);
	public abstract List<Employee> getEmployeeByAddress(String address);
	public abstract List<Employee> getAllEmployee();
	public abstract String modifyEmployee(Employee employee);
	public abstract String eraseEmployee(Integer id);
	public abstract Employee getEmployeeByIdPassword(Integer id, String password);
	
	public abstract Employee getEmployeeByEmailPassword(String email, String password);
}
