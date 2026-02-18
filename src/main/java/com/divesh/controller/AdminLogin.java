package com.divesh.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.divesh.constants.Status;
import com.divesh.entities.Admin;
import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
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

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class AdminLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		AdminService service = AdminServiceFactory.getInstanceAdminService();
		Admin admin = service.getAdminByEmailPassword(email, password);
		
		if(admin != null)
		{
			/*Sending Grievance's count according status with status name
			 * Both(status's count and status's name) are sent in different lists*/
			
			GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
			Long totalCount = grievanceService.getGrievanceCount();
			Long openCount = grievanceService.getGrievanceCountByStatus(Status.OPEN.toString());
			Long progressCount = grievanceService.getGrievanceCountByStatus(Status.IN_PROGRESS.toString());
			Long resolvedCount = grievanceService.getGrievanceCountByStatus(Status.RESOLVED.toString());
			List<Long> statusCount = new ArrayList<>();
			statusCount.add(totalCount);
			statusCount.add(openCount);
			statusCount.add(progressCount);
			statusCount.add(resolvedCount);
			List<String> statusLabels = new ArrayList<>();
			statusLabels.add("Total");
			statusLabels.add(Status.OPEN.toString());
			statusLabels.add(Status.IN_PROGRESS.toString());
			statusLabels.add(Status.RESOLVED.toString());
			
			/* Sending count of grievance according to Department
			 * Both (departments's name and count) are sent in different lists.
			 *  
			 * */
			
			
			List<Object[]> list2 = grievanceService.getGrievanceCountByDepartment();
			List<String> deptNames = new ArrayList<>();
			List<Long> deptCount = new ArrayList<>();
			
			for(Object arr[] : list2)
			{
				deptNames.add(arr[0].toString());
				deptCount.add((Long)arr[1]);
			}
			
			
			List<Object[]> list = grievanceService.getGrievanceCountByCategory();
			List<String> categoryNames = new ArrayList<>();
			List<Long> categoryCount = new ArrayList<>();
			
			for(Object arr[] : list)
			{
				categoryNames.add(arr[0].toString());
				categoryCount.add((Long)arr[1]);
			}
			
			/* Required in EmployeeAdd.jsp to display departments
			 * */
			DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
			List<Department> departments = departmentService.getAllDepartment();
			
			CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
			List<Category> categories = categoryService.getAllCategory();
			
			EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
			List<Employee> employees = employeeService.getAllEmployee();
			
			RequestDispatcher rd = request.getRequestDispatcher("AdminDashboard.jsp");
			
			HttpSession session = request.getSession();
			session.setAttribute("admin",admin);
			session.setAttribute("statusCount", statusCount);
			session.setAttribute("statusLabels", statusLabels);
			session.setAttribute("deptNames", deptNames);
			session.setAttribute("deptCount", deptCount);
			session.setAttribute("categoryNames", categoryNames);
			session.setAttribute("categoryCount", categoryCount);
			session.setAttribute("departments", departments);	// used in EmployeeAdd.jsp
			session.setAttribute("categories", categories);
			session.setAttribute("employees", employees);
			rd.forward(request, response);
			
		}
		else
		{
			request.setAttribute("errorMessage", "Invalid user ID or Password");
			RequestDispatcher rd = request.getRequestDispatcher("AdminLogin.jsp");
			rd.forward(request, response);
		}
		
	}

}
