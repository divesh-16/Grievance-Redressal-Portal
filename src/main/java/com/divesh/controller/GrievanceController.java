package com.divesh.controller;

import java.io.IOException;

import com.divesh.entities.Category;
import com.divesh.entities.Grievance;
import com.divesh.entities.Student;
import com.divesh.factory.CategoryServiceFactory;
import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.service.CategoryService;
import com.divesh.service.GrievanceService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class GrievanceController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private static GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		// read
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		Student student = (Student)session.getAttribute("student");
		String description = request.getParameter("description");
		String categoryIdStr = request.getParameter("categoryId");

		if (categoryIdStr == null || categoryIdStr.isBlank()) {
		    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
		    response.getWriter().write("Category is required");
		    return;
		}

		int categoryId = Integer.parseInt(categoryIdStr);
		CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
		Category category = categoryService.getCategoryById(categoryId);
		
		
		Grievance grievance = new Grievance();
		grievance.setStudent(student);
		grievance.setDescription(description);
		grievance.setCategory(category);
		
		String status = service.addGrievance(grievance);
		
		
		// 🔹 AJAX response
	    response.setContentType("text/plain");
	    response.getWriter().write(status);


	}

	
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		//update
	}

	
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		// delete
	}

}
