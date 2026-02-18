package com.divesh.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Student;
import com.divesh.factory.CategoryServiceFactory;
import com.divesh.factory.DepartmentServiceFactory;
import com.divesh.factory.StudentServiceFactory;
import com.divesh.service.CategoryService;
import com.divesh.service.DepartmentService;
import com.divesh.service.StudentService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CategoryCRUD extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("admin") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
		List<Category> categories = null;
		
		String tcid = request.getParameter("cid");
		String sbtn = request.getParameter("sbtn");
		
		if(sbtn == null)
		{
			categories = categoryService.getAllCategory();
		}
		else if(sbtn.equals("Refresh"))
		{
			categories = categoryService.getAllCategory();
		}
		else if(sbtn.equals("Search"))
		{
			Category category = categoryService.getCategoryById(Integer.parseInt(tcid));
			if(category != null)
			{
				categories = new ArrayList<>();
				categories.add(category);
			}
						
		}
		
		
		// get caller jsp
		String view = request.getParameter("__view");

		// fallback safety
		if (view == null || view.isBlank()) {
		    response.sendError(HttpServletResponse.SC_BAD_REQUEST,
		            "No target view specified");
		    return;
		}

		// forward BACK to caller
		
		RequestDispatcher rd = request.getRequestDispatcher(view);
		request.setAttribute("categories", categories);
		rd.forward(request, response);
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
		
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("admin") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		String method = request.getParameter("_method");
		
	    if ("PUT".equalsIgnoreCase(method)) {
	        doPut(request, response);
	        return;
	    }
	    if ("DELETE".equalsIgnoreCase(method)) {
	        doDelete(request, response);
	        return;
	    }
		
		String name = request.getParameter("name");
		String slaHours = request.getParameter("slaHours");
		String deptId = request.getParameter("deptId");
		
		//System.out.println(name+"\t"+deptId);
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
		Department department = departmentService.getDepartmentById(Integer.parseInt(deptId));
		
		Category category = new Category();
		category.setName(name);
		category.setSlaHours(Integer.parseInt(slaHours));
		category.setDepartment(department);
		
		CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
		
		String status = categoryService.addCategory(category);
		
		String message = "";
		
		if(status.toString().equals(RecordStatus.CATEGORY_SAVE_SUCCESS.toString()))
		{
			message = ("<div class=\"alert alert-success mt-3 text-center content\" role=\"alert\"> Record inserted Successfully "+status+ "</div>");
		}
		else
		{
			message = ("<div class=\"alert alert-danger mt-3 text-center content\" role=\"alert\"> Record not inserted Successfully :"+status+" </div>");
		}
		
		request.setAttribute("msg", message);
		RequestDispatcher rd = request.getRequestDispatcher("CategoryAdd.jsp");
		rd.forward(request, response);
		
		
		
	}

	
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String slaHours = request.getParameter("slaHours");
		String deptId = request.getParameter("deptId");
		
		//System.out.println(name+"\t"+deptId);
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
		Department department = departmentService.getDepartmentById(Integer.parseInt(deptId));
		
		Category category = new Category();
		category.setCategoryId(Integer.parseInt(id));
		category.setName(name);
		category.setSlaHours(Integer.parseInt(slaHours));
		category.setDepartment(department);
		
		CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
		String status = categoryService.modifyCategory(category);
		
		if(status.toString().equals(RecordStatus.CATEGORY_UPDATE_SUCCESS.toString()))
		{
			out.println("success");
		}
		else
		{
			out.println("failure");
		}
	}

	
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("id");
		
		CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
		
		String status = categoryService.eraseCategory(Integer.parseInt(id));
		
		if(status.toString().equals(RecordStatus.CATEGORY_DELETE_SUCCESS.toString()))
		{
			out.println("success");
		}
		else
		{
			out.println("failure");
		}
		
	}

}

