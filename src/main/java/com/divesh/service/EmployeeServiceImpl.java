package com.divesh.service;

import java.util.List;

import com.divesh.dao.EmployeeDao;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.factory.EmployeeDaoFactory;

public class EmployeeServiceImpl implements EmployeeService
{

	@Override
	public String addEmployee(Employee employee) 
	{
		employee.setName(employee.getName().toLowerCase());
		employee.setAddress(employee.getAddress().toLowerCase());
		employee.setEmail(employee.getEmail().toLowerCase());
		
		//employee.setPassword(employee.getPassword().toLowerCase());
		
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		String status = dao.saveEmployee(employee);
		
		return status;
	}

	@Override
	public Employee getEmployeeById(Integer id) 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		Employee employee = dao.fetchEmployeeById(id);
		if(employee != null)
		{
			employee.setAddress(employee.getAddress().toUpperCase());
			employee.setName(employee.getName().toUpperCase());
		}
		
		return employee;
	}

	@Override
	public List<Employee> getEmployeeByName(String name) 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		List<Employee> list = dao.fetchEmployeeByName(name);
		
		return list;
	}

	@Override
	public List<Employee> getEmployeeByAddress(String address) 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		List<Employee> list = dao.fetchEmployeeByAddress(address);
		
		return list;
	}

	@Override
	public List<Employee> getAllEmployee() 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		List<Employee> list = dao.fetchAll();
		
		return list;
	}

	@Override
	public String modifyEmployee(Employee employee) 
	{
		employee.setName(employee.getName().toLowerCase());
		employee.setAddress(employee.getAddress().toLowerCase());
		employee.setEmail(employee.getEmail().toLowerCase());
		
		//employee.setPassword(employee.getPassword().toLowerCase());
		
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		String status = dao.modify(employee);		
		return status;
	}

	@Override
	public String eraseEmployee(Integer id) 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		String status = dao.erase(id);
		
		return status;
	}

	@Override
	public List<Employee> getEmployeeByDeptId(Integer deptId) 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		List<Employee> list = dao.fetchEmployeeByDeptId(deptId);
		
		return list;
	}

	@Override
	public Employee getEmployeeByIdPassword(Integer id, String password) 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		Employee employee = dao.fetchEmployeeByIdPassword(id, password);
		
		if(employee != null)
		{
			employee.setAddress(employee.getAddress().toUpperCase());
			employee.setName(employee.getName().toUpperCase());
			
		}
		
		return employee;
	}

	@Override
	public Employee getEmployeeByEmailPassword(String email, String password) 
	{
		EmployeeDao dao = EmployeeDaoFactory.getInstanceEmployeeDao();
		Employee employee = dao.fetchEmployeeByEmailPassword(email, password);
		if(employee != null)
		{
			employee.setAddress(employee.getAddress().toUpperCase());
			employee.setName(employee.getName().toUpperCase());
		}
		
		return employee;
	}

}
