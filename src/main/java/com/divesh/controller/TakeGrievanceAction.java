package com.divesh.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.divesh.constants.RecordStatus;
import com.divesh.entities.Grievance;
import com.divesh.entities.GrievanceActionLog;
import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.service.GrievanceService;


public class TakeGrievanceAction extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("employee") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		String gid = request.getParameter("gid");
		String status = request.getParameter("status");
		String remark = request.getParameter("remark");
		
		GrievanceService grievanceService = GrievanceServiceFactory.getInstanceGrievanceService();
		Grievance grievance = grievanceService.getGrievanceById(Integer.parseInt(gid));
		
		GrievanceActionLog log = new GrievanceActionLog();
		log.setGrievance(grievance);
		log.setAction(remark);
		log.setOldStatus(grievance.getStatus().toString());
		log.setNewStatus(status);
		
		String action = grievanceService.takeAction(log);
		
		String msg = "";
		
		if(action.equals(RecordStatus.GRIEVANCE_UPDATE_SUCCESS.toString()))
		{
			msg = ("<div class=\"alert alert-success mt-3 text-center content\" role=\"alert\"> Record inserted Successfully "+status+ "</div>");
		}
		else
		{
			msg = ("<div class=\"alert alert-danger mt-3 text-center content\" role=\"alert\"> Record not update Successfully "+action+ "</div>");
		}
		
		RequestDispatcher rd = request.getRequestDispatcher("EmployeeDashboard.jsp");
		request.setAttribute("msg", msg);
		rd.forward(request, response);
		
		
	}

}
