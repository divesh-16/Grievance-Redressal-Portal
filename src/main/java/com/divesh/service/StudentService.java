package com.divesh.service;

import java.util.List;

import com.divesh.entities.Grievance;
import com.divesh.entities.Student;

public interface StudentService 
{
	public abstract String addStudent(Student student);
	public abstract Student getStudentById(Integer id);
	public abstract List<Student> getStudentByName(String name);
	public abstract List<Student> getStudentByAddress(String address);
	public abstract List<Student> getAllStudent();
	public abstract String modifyStudent(Student student);
	public abstract String eraseStudent(Integer student);
	public abstract Student getStudentByIdPassword(Integer id, String password);
	public abstract List<Grievance> getGrievanceOfStudent(Student student);
	public abstract Student getStudentByEmailPassword(String email, String password);
}
