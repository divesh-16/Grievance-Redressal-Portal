package com.divesh.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.divesh.entities.Category;
import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceAttachments;
import com.divesh.entities.Student;
import com.divesh.factory.CategoryServiceFactory;
import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.service.CategoryService;
import com.divesh.service.GrievanceService;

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
public class ReportGrievance extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		try
		{
			HttpSession session = request.getSession(false);
			if (session == null || session.getAttribute("student") == null) {
			    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			    response.getWriter().write("Session expired. Please login again.");
			    return;
			}

		    Student student =(Student) session.getAttribute("student");
		    CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
		    List<Category> categories = categoryService.getAllCategory();
		    
		    RequestDispatcher rd = request.getRequestDispatcher("ReportComplaint.jsp");
		    request.setAttribute("categories", categories);
		 // ✅ Forward to JSP
		    rd.forward(request, response);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		try
		{
			HttpSession session = request.getSession(false);
			if (session == null || session.getAttribute("student") == null) {
			    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			    response.getWriter().write("Session expired. Please login again.");
			    return;
			}
			
			Student student = (Student) session.getAttribute("student");
			
			String description = request.getParameter("description");
			Integer categoryId = Integer.parseInt( request.getParameter("categoryId"));
			
			CategoryService categoryService = CategoryServiceFactory.getInstanceCategoryService();
			Category category = categoryService.getCategoryById(categoryId);
			
			Grievance grievance = new Grievance();
			grievance.setStudent(student);
			grievance.setDescription(description);
			grievance.setCategory(category);
		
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
			
		    request.setAttribute("msg", status);
			request.setAttribute("grievances", grievanceService.getGrievanceByStudent(student));
			request.getRequestDispatcher("StudentDashboard.jsp").forward(request, response);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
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


}
