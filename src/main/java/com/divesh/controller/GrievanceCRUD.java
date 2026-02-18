package com.divesh.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.divesh.constants.RecordStatus;
import com.divesh.constants.Status;
import com.divesh.entities.Category;
import com.divesh.entities.Department;
import com.divesh.entities.Employee;
import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceAttachments;
import com.divesh.entities.Student;
import com.divesh.factory.CategoryServiceFactory;
import com.divesh.factory.DepartmentServiceFactory;
import com.divesh.factory.EmployeeServiceFactory;
import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.factory.StudentServiceFactory;
import com.divesh.service.CategoryService;
import com.divesh.service.DepartmentService;
import com.divesh.service.EmployeeService;
import com.divesh.service.GrievanceService;
import com.divesh.service.StudentService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024, // 1MB
	    maxFileSize = 5 * 1024 * 1024,    // 5MB per file
	    maxRequestSize = 20 * 1024 * 1024 // 20MB total
	)
public class GrievanceCRUD extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("admin") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
		List<Grievance> grievances = null;
		
		String gid = request.getParameter("gid");
		String sbtn = request.getParameter("sbtn");
		
		if(sbtn == null)
		{
			grievances = grievanceService.getAllGrievance();		
		}
		else if(sbtn.equals("Refresh"))
		{
			grievances = grievanceService.getAllGrievance();
		}
		else if(sbtn.equals("Search"))
		{
			Grievance grievance = grievanceService.getGrievanceById(Integer.parseInt(gid));
			
			
			if(grievance != null)
			{
				grievances = new ArrayList<>();
				grievances.add(grievance);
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
		request.setAttribute("grievances", grievances);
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
	    
	    String userId = request.getParameter("userId");
	    String categoryId = request.getParameter("categoryId");
	    String description = request.getParameter("description");
	    
	    //response.getWriter().println(userId+" "+categoryId+" "+description);
	    
	    StudentService studentService = StudentServiceFactory.getInstanceStudentService();
	    Student student = studentService.getStudentById(Integer.parseInt(userId));
	    
	    CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
	    Category category = categoryService.getCategoryById(Integer.parseInt(categoryId));
	    
	    Grievance grievance = new Grievance();
	    grievance.setStudent(student);
	    grievance.setCategory(category);
	    grievance.setDescription(description);
		
	 // 🔹 Handle attachments
	    List<GrievanceAttachments> attachments = new ArrayList<>();

	    for (Part part : request.getParts()) {
	        if ("photos".equals(part.getName()) && part.getSize() > 0) {

	            String fileName = extractFileName(part);
	            String fileType = part.getContentType();

	            // ✔ Allow only images
	            if (!fileType.startsWith("image/")) {
	                continue;
	            }

	            byte[] photoBytes = part.getInputStream().readAllBytes();

	            GrievanceAttachments attachment = new GrievanceAttachments();
	            attachment.setFileName(fileName);
	            attachment.setFileType(fileType);
	            attachment.setPhoto(photoBytes);
	            attachment.setGrievance(grievance);

	            attachments.add(attachment);
	        }
	    }
	    
	   
	    grievance.setAttachments(attachments);
	    
	    GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
	    String status = grievanceService.addGrievance(grievance);


		
		
		String message = "";
		
		if(status.toString().equals(RecordStatus.GRIEVANCE_SAVE_SUCCESS.toString()))
		{
			message = ("<div class=\"alert alert-success mt-3 text-center content\" role=\"alert\"> Record inserted Successfully "+status+ "</div>");
		}
		else
		{
			message = ("<div class=\"alert alert-danger mt-3 text-center content\" role=\"alert\"> Record not inserted Successfully :"+status+" </div>");
		}
		
		request.setAttribute("msg", message);
		RequestDispatcher rd = request.getRequestDispatcher("GrievanceAdd.jsp");
		rd.forward(request, response);
		
	}
	
	// helper function to extractfile
	private String extractFileName(Part part) 
	{
	    String contentDisp = part.getHeader("content-disposition");
	    for (String token : contentDisp.split(";")) {
	        if (token.trim().startsWith("filename")) {
	            return token.substring(token.indexOf('=') + 1)
	                        .trim()
	                        .replace("\"", "");
	        }
	    }
	    return "unknown.jpg";
	}

	
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("id");
		String description = request.getParameter("description");
		String status = request.getParameter("status");
		String empId = request.getParameter("empId");
		String userId = request.getParameter("userId");
		String categoryId = request.getParameter("categoryId");
		GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
		
		Grievance grievance = grievanceService.getGrievanceById(Integer.parseInt(id));
		
		//System.out.println(id+" "+description+" "+status+" "+empId+" "+userId+" "+categoryId);
		grievance.setDescription(description);
		if(!status.isEmpty())
		{
			switch(status)
			{
				case "open" :
					grievance.setStatus(Status.OPEN);
					break;
				case "assigned" :
					grievance.setStatus(Status.ASSIGNED);
					break;
				case "inprogress" :
					grievance.setStatus(Status.IN_PROGRESS);
					break;
				case "resolved" :
					grievance.setStatus(Status.RESOLVED);
					break;
				case "closed" :
					grievance.setStatus(Status.CLOSED);
					break;
				case "escalated" :
					grievance.setStatus(Status.ESCALATED);
					break;
				default :
					//System.out.println("Invalid input");
					out.println("failure");
			}
		}
		
		
		if(!empId.equals("null"))
		{
			EmployeeService employeeService = EmployeeServiceFactory.getInstanceEmployeeService();
			Employee employee = employeeService.getEmployeeById(Integer.parseInt(empId));
			if(employee != null)
			{
				grievance.setEmployee(employee);
			}
			
		}
		
		if(!userId.equals("") || !userId.isEmpty())
		{
			StudentService studentService = StudentServiceFactory.getInstanceStudentService();
			Student student = studentService.getStudentById(Integer.parseInt(userId));
			grievance.setStudent(student);
		}
		
		CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
		Category category = categoryService.getCategoryById(Integer.parseInt(categoryId));
		grievance.setCategory(category);
		
		
		String grivanceStatus = grievanceService.modifyGrievance(grievance);
		
		
		if(grivanceStatus.toString().equals(RecordStatus.GRIEVANCE_UPDATE_SUCCESS.toString()))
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
		
		GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
		String status = grievanceService.eraseGrievance(Integer.parseInt(id));
		
		if(status.toString().equals(RecordStatus.GRIEVANCE_DELETE_SUCCESS.toString()))
		{
			out.println("success");
		}
		else
		{
			out.println("failure");
		}
	}

}

