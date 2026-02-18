package com.divesh.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.divesh.factory.GrievanceServiceFactory;
import com.divesh.service.GrievanceService;


public class SLAMonitor extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("admin") == null) {
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Session expired. Please login again.");
		    return;
		}
		
		GrievanceService service = GrievanceServiceFactory.getInstanceGrievanceService();
		List<Object[]> list = service.getSLADetails();
		
		RequestDispatcher rd = request.getRequestDispatcher("SLAMonitor.jsp");
		request.setAttribute("slaList", list);
		rd.forward(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		
	}

}
