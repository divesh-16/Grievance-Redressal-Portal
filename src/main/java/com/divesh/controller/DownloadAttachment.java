package com.divesh.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.OutputStream;

import com.divesh.entities.GrievanceAttachments;
import com.divesh.factory.GrievanceAttachmentsServiceFactory;
import com.divesh.service.GrievanceAttachmentsService;


public class DownloadAttachment extends HttpServlet 
{
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("student") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		GrievanceAttachmentsService grievanceAttachmentsService = GrievanceAttachmentsServiceFactory.getInstanceGrievanceAttachmentsService();
		GrievanceAttachments attachment = grievanceAttachmentsService.getGrievanceAttachmentsById(id);
		
		if(attachment == null || attachment.getPhoto() == null)
		{
			 response.sendError(HttpServletResponse.SC_NOT_FOUND);
	         return;
		}
		
		response.setContentType(attachment.getFileType());
		response.setHeader(
				"Content-Disposition", 
				 "attachment; filename=\"" + attachment.getFileName() + "\""
		);
		
		
		OutputStream out = response.getOutputStream();
		out.write(attachment.getPhoto());
		out.flush();
	}

}


