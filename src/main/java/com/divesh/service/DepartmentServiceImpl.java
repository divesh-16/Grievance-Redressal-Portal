package com.divesh.service;

import java.util.List;

import com.divesh.dao.DepartmentDao;
import com.divesh.entities.Department;
import com.divesh.entities.Student;
import com.divesh.factory.DepartmentDaoFactory;

public class DepartmentServiceImpl implements DepartmentService
{

	@Override
	public String addDepartment(Department department) 
	{
		department.setHOD(department.getHOD().toLowerCase());
		department.setName(department.getName().toLowerCase());
		
		DepartmentDao dao = DepartmentDaoFactory.getInstanceDepartmentDao();
		String status = dao.saveDepartment(department);
		
		return status;
		
	}

	@Override
	public Department getDepartmentById(Integer id) 
	{
		DepartmentDao dao = DepartmentDaoFactory.getInstanceDepartmentDao();
		Department department = dao.fetchDepartmentById(id);
		
		return department;
	}

	@Override
	public List<Department> getDepartmentByName(String name) 
	{
		DepartmentDao dao = DepartmentDaoFactory.getInstanceDepartmentDao();
		List<Department> list = dao.fetchDepartmentByName(name);
		return list;
	}

	@Override
	public List<Department> getAllDepartment() 
	{
		DepartmentDao dao = DepartmentDaoFactory.getInstanceDepartmentDao();
		List<Department> list = dao.fetchAll();
		return list;
	}

	@Override
	public String modifyDepartment(Department department) 
	{
		department.setHOD(department.getHOD().toLowerCase());
		department.setName(department.getName().toLowerCase());
		
		DepartmentDao dao = DepartmentDaoFactory.getInstanceDepartmentDao();
		String status = dao.modify(department);
		
		return status;
	}

	@Override
	public String eraseDepartment(Integer id) 
	{
		DepartmentDao dao = DepartmentDaoFactory.getInstanceDepartmentDao();
		String status = dao.erase(id);
		
		return status;
	}

}
