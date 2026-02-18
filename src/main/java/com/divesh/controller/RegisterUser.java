package com.divesh.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Student;
import com.divesh.factory.StudentServiceFactory;
import com.divesh.service.StudentService;


public class RegisterUser extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String dob = request.getParameter("dob");
		String adhar = request.getParameter("adhar");
		String section = request.getParameter("section");
		String gender = request.getParameter("gender");
				
		//System.out.println(name+"\t"+address+"\t"+email+"\t"+password+"\t"+dob+"\t"+adhar+"\t"+section+"\t"+gender);
		
		StudentService studentService = StudentServiceFactory.getInstanceStudentService();
		
		Student student = new Student();
		student.setName(name);
		student.setAddress(address);
		student.setEmail(email);
		student.setPassword(password);
		student.setAdhar(adhar);
		student.setDob(LocalDate.parse(dob));
		student.setGender(gender);
		student.setSection(section);
		
		String status = studentService.addStudent(student);
		String message = "";
		
		if(status.toString().equals(RecordStatus.STUDENT_SAVE_SUCCESS.toString()))
		{
			message = ("<div class=\"alert alert-success mt-3 text-center content\" role=\"alert\"> Record inserted Successfully "+status+ "</div>");
		}
		else
		{
			message = ("<div class=\"alert alert-danger mt-3 text-center content\" role=\"alert\"> Record not inserted Successfully :"+status+" </div>");
		}
		
		request.setAttribute("msg", message);
		RequestDispatcher rd = request.getRequestDispatcher("RegisterNewUser.jsp");
		rd.forward(request, response);
		
	}

}
