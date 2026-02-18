package com.divesh.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Student;
import com.divesh.factory.StudentServiceFactory;
import com.divesh.service.StudentService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class StudentCRUD extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("admin") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		StudentService studentService = StudentServiceFactory.getInstanceStudentService();
		List<Student> students = null;
		
		String tsid = request.getParameter("sid");
		String sbtn = request.getParameter("sbtn");
		
		if(sbtn == null)
		{
			students = studentService.getAllStudent();
		}
		else if(sbtn.equals("Refresh"))
		{
			students = studentService.getAllStudent();
		}
		else if(sbtn.equals("Search"))
		{
			Student student = studentService.getStudentById(Integer.parseInt(tsid));
			if(student != null)
			{
				students = new ArrayList<>();
				students.add(student);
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
		request.setAttribute("students", students);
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
		
		
		
		System.out.println(name+"\t"+address+"\t"+email+"\t"+password+"\t"+dob+"\t"+adhar+"\t"+section+"\t"+gender);
		
		
		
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
		RequestDispatcher rd = request.getRequestDispatcher("UserAdd.jsp");
		rd.forward(request, response);
		
		
		
	}

	
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("sid");
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String adhar = request.getParameter("adhar");
		String gender = request.getParameter("gender");
		String dob = request.getParameter("dob");
		String section = request.getParameter("section");
		
		//System.out.println(id+" "+name+" "+address+" "+email+" "+password);
		
		Student student = new Student();
		student.setSid(Integer.parseInt(id));
		student.setName(name);
		student.setAddress(address);
		student.setEmail(email);
		student.setPassword(password);
		student.setAdhar(adhar);
		student.setGender(gender);
		student.setDob(LocalDate.parse(dob));
		student.setSection(section);
		
		StudentService studentService = StudentServiceFactory.getInstanceStudentService();
		String status = studentService.modifyStudent(student);
		
		if(status.toString().equals(RecordStatus.STUDENT_UPDATE_SUCCESS.toString()))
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
		
		String id = request.getParameter("sid");
		
		StudentService studentService = StudentServiceFactory.getInstanceStudentService();
		String status = studentService.eraseStudent(Integer.parseInt(id));
		
		if(status.toString().equals(RecordStatus.STUDENT_DELETE_SUCCESS.toString()))
		{
			out.println("success");
		}
		else
		{
			out.println("failure");
		}
		
	}

}

