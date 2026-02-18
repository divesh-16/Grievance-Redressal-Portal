package com.divesh.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.divesh.constants.Status;
import com.divesh.entities.Admin;
import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Grievance;
import com.divesh.factory.AdminServiceFactory;
import com.divesh.factory.CategoryServiceFactory;
import com.divesh.factory.DepartmentServiceFactory;
import com.divesh.factory.EmployeeServiceFactory;
import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.service.AdminService;
import com.divesh.service.CategoryService;
import com.divesh.service.DepartmentService;
import com.divesh.service.EmployeeService;
import com.divesh.service.GrievanceService;


public class EmployeeLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
		Employee employee = employeeService.getEmployeeByEmailPassword(email, password);
		
		
		
		if(employee != null)
		{
			GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
			List<Grievance> grievances = grievanceService.getGrievanceByEmployee(employee);
			
			Long totalCount = grievanceService.getGrievanceCountByEmployee(employee.getEmpId());
			Long pendingCount = grievanceService.getGrievanceCountPendingByEmployee(employee.getEmpId());
			Long resolvedCount = grievanceService.getGrievanceCountResolvedByEmployee(employee.getEmpId());
			Long breachedCount = grievanceService.getGrievanceCountBreachedByEmployee(employee.getEmpId());
			
			
			
			RequestDispatcher rd = request.getRequestDispatcher("EmployeeDashboard.jsp");
			
			HttpSession session = request.getSession();
			session.setAttribute("employee",employee);
			session.setAttribute("grievances", grievances);
			session.setAttribute("totalCount", totalCount);
			session.setAttribute("breachedCount", breachedCount);
			session.setAttribute("resolvedCount", resolvedCount);
			session.setAttribute("pendingCount", pendingCount);
			
			rd.forward(request, response);
			
		}
		else
		{
			request.setAttribute("errorMessage", "Invalid user ID or Password");
			RequestDispatcher rd = request.getRequestDispatcher("EmployeeLogin.jsp");
			rd.forward(request, response);
		}
	}

}
