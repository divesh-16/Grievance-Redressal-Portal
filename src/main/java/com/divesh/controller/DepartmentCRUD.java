package com.divesh.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.factory.DepartmentServiceFactory;
import com.divesh.factory.EmployeeServiceFactory;
import com.divesh.service.DepartmentService;
import com.divesh.service.EmployeeService;


public class DepartmentCRUD extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("admin") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
		List<Department> departments = null;
		
		String deptId = request.getParameter("deptId");
		String sbtn = request.getParameter("sbtn");
		
		if(sbtn == null)
		{
			departments = departmentService.getAllDepartment();		
		}
		else if(sbtn.equals("Refresh"))
		{
			departments = departmentService.getAllDepartment();	
		}
		else if(sbtn.equals("Search"))
		{
			Department department = departmentService.getDepartmentById(Integer.parseInt(deptId));
			
			if(department != null)
			{
				departments = new ArrayList<>();
				departments.add(department);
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
		request.setAttribute("departments", departments);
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
		String hod = request.getParameter("hod");
		String contact = request.getParameter("contact"); 
		
		
		
		//System.out.println(name+"\t"+address+"\t"+email+"\t"+password+"\t"+dob+"\t"+adhar+"\t"+section+"\t"+gender);
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
		
		Department department = new Department();
		department.setName(name);
		department.setHOD(hod);
		department.setContact(contact);
		
	
		
		String status = departmentService.addDepartment(department);
		
		
		
		
		String message = "";
		
		if(status.toString().equals(RecordStatus.DEPARTMENT_SAVE_SUCCESS.toString()))
		{
			message = ("<div class=\"alert alert-success mt-3 text-center content\" role=\"alert\"> Record inserted Successfully "+status+ "</div>");
		}
		else
		{
			message = ("<div class=\"alert alert-danger mt-3 text-center content\" role=\"alert\"> Record not inserted Successfully :"+status+" </div>");
		}
		
		request.setAttribute("msg", message);
		RequestDispatcher rd = request.getRequestDispatcher("DepartmentAdd.jsp");
		rd.forward(request, response);
	}

	
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String hod = request.getParameter("hod");
		String contact = request.getParameter("contact"); 
		
		
		//System.out.println(id+" "+name+" "+address+" "+email+" "+password+adhar+" "+gender+" "+dob+" "+section+" "+deptId);
		
		Department department = new Department();
		department.setDeptId(Integer.parseInt(id));
		department.setName(name);
		department.setHOD(hod);
		department.setContact(contact);
		
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();

		
		String status = departmentService.modifyDepartment(department);
		
		
		if(status.toString().equals(RecordStatus.DEPARTMENT_UPDATE_SUCCESS.toString()))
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
		
		//System.out.println(id);
		
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
		String status = departmentService.eraseDepartment(Integer.parseInt(id));
		
		if(status.toString().equals(RecordStatus.DEPARTMENT_DELETE_SUCCESS.toString()))
		{
			out.println("success");
		}
		else
		{
			out.println("failure");
		}	
	}

}
