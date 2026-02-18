package com.divesh.dao;

import java.util.List;

import com.divesh.entities.Grievance;
import com.divesh.entities.Student;

public interface StudentDao 
{
	public abstract String saveStudent(Student student);
	public abstract Student fetchStudentById(Integer id);
	public abstract List<Student> fetchStudentByName(String name);
	public abstract List<Student> fetchStudentByAddress(String address);
	public abstract List<Student> fetchAll();
	public abstract String modify(Student student);
	public abstract String erase(Integer id);
	public abstract Student fetchStudentByIdPassword(Integer id, String password); 
	public abstract Student fetchStudentByEmailPassword(String email, String password); 
	public abstract List<Grievance> fetchGrievanceOfStudent(Student student);
}
