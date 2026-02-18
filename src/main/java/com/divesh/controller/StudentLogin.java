package com.divesh.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.divesh.entities.Category;
import com.divesh.entities.Grievance;
import com.divesh.entities.Student;
import com.divesh.factory.CategoryServiceFactory;
import com.divesh.factory.StudentServiceFactory;
import com.divesh.service.CategoryService;
import com.divesh.service.StudentService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class StudentLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String email = request.getParameter("emailId");
		String password = request.getParameter("password");
		
		StudentService service = StudentServiceFactory.getInstanceStudentService();
		Student student = service.getStudentByEmailPassword(email, password);
		
		
		if(student != null)
		{
			CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
	        List<Category> categories = categoryService.getAllCategory();
			
	        List<Grievance> grievances = service.getGrievanceOfStudent(student);
			HttpSession session = request.getSession();
			session.setAttribute("student",student);
			
			RequestDispatcher rd = request.getRequestDispatcher("StudentDashboard.jsp");
			request.setAttribute("categories", categories);
			request.setAttribute("grievances", grievances);
			rd.forward(request, response);
		}
		else
		{
			request.setAttribute("errorMessage", "Invalid user email ID or Password");
			RequestDispatcher rd = request.getRequestDispatcher("StudentLogin.jsp");
			rd.forward(request, response);
		}
	}

}
