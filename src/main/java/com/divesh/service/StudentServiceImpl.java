package com.divesh.service;

import java.util.List;

import com.divesh.dao.StudentDao;
import com.divesh.entities.Grievance;
import com.divesh.entities.Student;
import com.divesh.factory.StudentDaoFactory;

public class StudentServiceImpl implements StudentService
{

	@Override
	public String addStudent(Student student)
	{
		student.setAddress(student.getAddress().toLowerCase());
		student.setName(student.getName().toLowerCase());
		student.setEmail(student.getEmail().toLowerCase());
		student.setPassword(student.getPassword().toLowerCase());
		student.setSection(student.getSection().toLowerCase());
		student.setGender(student.getGender().toLowerCase());
		
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		String status = dao.saveStudent(student);
		
		return status;
	}

	@Override
	public Student getStudentById(Integer id)
	{
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		Student student = dao.fetchStudentById(id);
		
		return student;
	}

	@Override
	public List<Student> getStudentByName(String name) 
	{
		name = name.toLowerCase();
		
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		List<Student> list = dao.fetchStudentByName(name);
		
		return list;
	}

	@Override
	public List<Student> getStudentByAddress(String address) 
	{
		address = address.toLowerCase();
		
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		List<Student> list = dao.fetchStudentByAddress(address);
		
		return list;
	}

	@Override
	public List<Student> getAllStudent() 
	{
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		List<Student> list = dao.fetchAll();
		
		return list;
	}

	@Override
	public String modifyStudent(Student student) 
	{
		student.setAddress(student.getAddress().toLowerCase());
		student.setName(student.getName().toLowerCase());
		student.setEmail(student.getEmail().toLowerCase());
		student.setPassword(student.getPassword().toLowerCase());
		student.setSection(student.getSection().toLowerCase());
		student.setGender(student.getGender().toLowerCase());
		
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		String status = dao.modify(student);
		
		return status;
	}

	@Override
	public String eraseStudent(Integer id) 
	{
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		String status = dao.erase(id);
		
		return status;
	}

	@Override
	public Student getStudentByIdPassword(Integer id, String password) 
	{
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		Student student = dao.fetchStudentByIdPassword(id, password);
		
		if(student != null)
		{
			student.setName(student.getName().toUpperCase());
			student.setAddress(student.getAddress().toUpperCase());
		}
		
		return student;
	}

	@Override
	public List<Grievance> getGrievanceOfStudent(Student student) 
	{
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		List<Grievance> list = dao.fetchGrievanceOfStudent(student);
		
		
		if(list != null)
		{
			for(Grievance grievance : list)
			{
				grievance.setDescription(grievance.getDescription().toLowerCase());
			}
		}
		
		return list;
		
	}

	@Override
	public Student getStudentByEmailPassword(String email, String password) 
	{
		StudentDao dao = StudentDaoFactory.getInstanceStudentDao();
		Student student = dao.fetchStudentByEmailPassword(email, password);
		
		if(student != null)
		{
			student.setName(student.getName().toUpperCase());
			student.setAddress(student.getAddress().toUpperCase());
		}
		
		return student;
	}


}
