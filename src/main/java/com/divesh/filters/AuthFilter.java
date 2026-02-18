package com.divesh.filters;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class AuthFilter extends HttpFilter implements Filter 
{
       
   
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException 
	{
		 HttpServletRequest req = (HttpServletRequest) request;
         HttpServletResponse res = (HttpServletResponse) response;

         HttpSession session = req.getSession(false);

        // Check login attribute
         if (session == null || session.getAttribute("student") == null) {
             res.sendRedirect(req.getContextPath() + "/StudentLogin.jsp");
             return;
        }

		chain.doFilter(request, response);
	}

	

}
