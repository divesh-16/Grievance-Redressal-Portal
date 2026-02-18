package com.divesh.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Student;
import com.divesh.factory.DepartmentServiceFactory;
import com.divesh.factory.EmployeeServiceFactory;
import com.divesh.factory.StudentServiceFactory;
import com.divesh.service.DepartmentService;
import com.divesh.service.EmployeeService;
import com.divesh.service.StudentService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class EmployeeCRUD extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("admin") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
		List<Employee> employees = null;
		
		String teid = request.getParameter("eid");
		String sbtn = request.getParameter("sbtn");
		
		if(sbtn == null)
		{
			employees = employeeService.getAllEmployee();			
		}
		else if(sbtn.equals("Refresh"))
		{
			employees = employeeService.getAllEmployee();
		}
		else if(sbtn.equals("Search"))
		{
			Employee employee = employeeService.getEmployeeById(Integer.parseInt(teid));
			
			if(employee != null)
			{
				employees = new ArrayList<>();
				employees.add(employee);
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
		request.setAttribute("employees", employees);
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
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String dob = request.getParameter("dob");
		String adhar = request.getParameter("adhar");
		String section = request.getParameter("section");
		String gender = request.getParameter("gender");
		String deptId = request.getParameter("deptId"); 
		
		
		
		//System.out.println(name+"\t"+address+"\t"+email+"\t"+password+"\t"+dob+"\t"+adhar+"\t"+section+"\t"+gender);
		EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
		
		Employee employee = new Employee();
		employee.setName(name);
		employee.setAddress(address);
		employee.setEmail(email);
		employee.setPassword(password);
		employee.setDob(LocalDate.parse(dob));
		employee.setAdhar(adhar);
		employee.setGender(gender);
		employee.setSection(section);
		
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
		Department department = departmentService.getDepartmentById(Integer.parseInt(deptId));
		if(department != null)
		{
			employee.setDepartment(department);
		}
		
		String status = employeeService.addEmployee(employee);
		
		
		
		
		String message = "";
		
		if(status.toString().equals(RecordStatus.EMPLOYEE_SAVE_SUCCESS.toString()))
		{
			message = ("<div class=\"alert alert-success mt-3 text-center content\" role=\"alert\"> Record inserted Successfully "+status+ "</div>");
		}
		else
		{
			message = ("<div class=\"alert alert-danger mt-3 text-center content\" role=\"alert\"> Record not inserted Successfully :"+status+" </div>");
		}
		
		request.setAttribute("msg", message);
		RequestDispatcher rd = request.getRequestDispatcher("EmployeeAdd.jsp");
		rd.forward(request, response);
		
		
		
	}

	
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String adhar = request.getParameter("adhar");
		String gender = request.getParameter("gender");
		String dob = request.getParameter("dob");
		String section = request.getParameter("section");
		String deptId = request.getParameter("deptId");
		
		//System.out.println(id+" "+name+" "+address+" "+email+" "+password+adhar+" "+gender+" "+dob+" "+section+" "+deptId);
		
		Employee employee = new Employee();
		employee.setEmpId(Integer.parseInt(id));
		employee.setName(name);
		employee.setAddress(address);
		employee.setEmail(email);
		employee.setPassword(password);
		employee.setAdhar(adhar);
		employee.setGender(gender);
		employee.setDob(LocalDate.parse(dob));
		employee.setSection(section);
		
		DepartmentService departmentService = DepartmentServiceFactory.getInstanceDepartmentService();
		Department department = departmentService.getDepartmentById(Integer.parseInt(deptId));
		
		employee.setDepartment(department);
		
	
		EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
		
		String status = employeeService.modifyEmployee(employee);
		
		
		if(status.toString().equals(RecordStatus.EMPLOYEE_UPDATE_SUCCESS.toString()))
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
		
		EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
		String status = employeeService.eraseEmployee(Integer.parseInt(id));
		
		if(status.toString().equals(RecordStatus.EMPLOYEE_DELETE_SUCCESS.toString()))
		{
			out.println("success");
		}
		else
		{
			out.println("failure");
		}			
		
	}

}

