<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %> 
<%@ page import="java.time.LocalDate" %>   
<%@ page import="com.divesh.entities.Student"%>
<%
	session = request.getSession(false);
	if (session == null || session.getAttribute("admin") == null) {
	    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	    response.getWriter().write("Session expired. Please login again.");
	    return;
	}
	
%>  
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>

</head>
<body>
<!-- Header -->
<%@ include file="AdminHeader.jsp" %>

<!-- Sidebar -->
<%@ include file="AdminSidebar.jsp" %>

<%
	String sid = request.getParameter("sid");

	if(sid == null)
	{
		sid="";
	}
	
	String sbtn = request.getParameter("sbtn");
	
	if(sbtn != null && sbtn.equals("Refresh"))
	{
		sid="";
	}
	
%>

<div class="content">
<h2 class="text-center">Student Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	
	
    <form class="d-flex" role="search" method="get" action="./StudentCRUD">
      <input type="hidden" name="__view" value="UserDisplay.jsp">
      <input class="form-control me-2" type="search" placeholder="Enter Student ID :" value="<%=sid %>" name="sid" aria-label="Search"/>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Search">Search</button>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Refresh">Refresh</button>
    </form>
  </div>


<!-- Table Logic -->
<div class="table-responsive mt-4" style="max-height:500px; overflow-y:auto;">
<table class="table table-striped table-bordered table-hover ">
<thead>
    <tr class="table-dark">
      <th scope="col">SID</th>
      <th scope="col">NAME</th>
      <th scope="col">Address</th>
      <th scope="col">Email</th>
      <th scope="col">Password</th>
      <th scope="col">Adhar</th>
      <th scope="col">Gender</th>
      <th scope="col">BirthDate</th>
      <th scope="col">Section</th>
    </tr>
  </thead>
  
  
<%
	List<Student> L = (List<Student>) request.getAttribute("students");

	if(L== null || L.isEmpty())
	{
%>

		<tr>
			<td colspan="5">No Data Found</td>
		</tr>

<%
	}
	else
	{
		for(Student s : L)
		{
			int tsid = s.getSid();
			String name = s.getName();
			String address = s.getAddress();
			String email = s.getEmail();
			String password = s.getPassword();
			String adhar = s.getAdhar();
			LocalDate dob = s.getDob();
			String section = s.getSection();
			String gender = s.getGender();
			
			String cls = "";
%>
			<tr class = "<%=cls%>">
			  <td><%=tsid%></td>
		      <td><%=name %></td>
		      <td><%=address %></td>
		      <td><%=email %></td>
		      <td><%=password %></td>
		      <td><%=adhar %></td>
		      <td><%=gender %></td>
		      <td><%=dob %></td>
		      <td><%=section %></td>
	    	</tr>
<%		
		
		}//for
	}// else
%>
  
    
</table>
</div>
    
</div>

<footer>
    © 2025 Grievance Redressal Portal
</footer>

</body>
</html>