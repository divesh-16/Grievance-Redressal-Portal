package com.divesh.controller;

import java.io.IOException;
import java.util.List;

import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceAttachments;
import com.divesh.entities.Student;
import com.divesh.factory.GrievanceAttachmentsServiceFactory;
import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.service.GrievanceAttachmentsService;
import com.divesh.service.GrievanceService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class TrackGrievance extends HttpServlet {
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
			
			Student student = (Student)session.getAttribute("student");
			
			Integer gid = Integer.parseInt(request.getParameter("gid"));
			
			GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
			Grievance grievance = grievanceService.getGrievanceByIdAndStudent(gid, student.getSid());
			
			
			if(grievance != null)
			{
				GrievanceAttachmentsService grievanceAttachmentsService = GrievanceAttachmentsServiceFactory.getInstanceGrievanceAttachmentsService();
				List<GrievanceAttachments> attachments = grievanceAttachmentsService.getGrievanceAttachmentsByGrievance(gid);
				
				request.setAttribute("grievance", grievance);
				request.setAttribute("attachments", attachments);
				
				request.getRequestDispatcher("TrackComplaint.jsp")
					.forward(request, response);;
				
			}
			else
			{
				String msg = ("<div class=\"alert alert-danger mt-3 text-center content\" role=\"alert\"> Grievance with ID "+gid+" not found </div>");
				request.setAttribute("message",msg );
				request.getRequestDispatcher("StudentDashboard.jsp")
				.forward(request, response);
			}
			
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
	}

}
