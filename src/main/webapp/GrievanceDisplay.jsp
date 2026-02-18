<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>   
<%@ page import="com.divesh.entities.Employee"%>  
<%@ page import="com.divesh.entities.Department"%>
<%@ page import="com.divesh.entities.Grievance"%>
<%@ page import="com.divesh.entities.Student"%>
<%@ page import="com.divesh.entities.Category"%>
<%@ page import="java.time.LocalDateTime"%>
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
	String gid = request.getParameter("gid");

	if(gid == null)
	{
		gid="";
	}
	
	String sbtn = request.getParameter("sbtn");
	
	if(sbtn != null && sbtn.equals("Refresh"))
	{
		gid="";
	}
	
%>

<div class="content">
<h2 class="text-center">Grievance Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	
	
    <form class="d-flex" role="search" method="get" action="./GrievanceCRUD">
      <input type="hidden" name="__view" value="GrievanceDisplay.jsp">
      <input class="form-control me-2" type="search" placeholder="Enter Grievance ID :" value="<%=gid %>" name="gid" aria-label="Search"/>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Search">Search</button>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Refresh">Refresh</button>
    </form>
  </div>


<!-- Table Logic -->
<div class="table-responsive mt-4" style="max-height:500px; overflow-y:auto;">
<table class="table table-striped table-bordered table-hover ">
<thead>
    <tr class="table-dark">
      <th scope="col">GID</th>
      <th scope="col">Description</th>
      <th scope="col">Date Updated</th>
      <th scope="col">Status</th>
      <th scope="col">Category</th>
      <th scope="col">Department</th>
      <th scope="col">Assigned To</th>
      <th scope="col">User</th>
    </tr>
  </thead>
  
  
<%
	List<Grievance> L = (List<Grievance>) request.getAttribute("grievances");

	if(L== null || L.isEmpty())
	{
%>

		<tr>
			<td colspan="10">No Data Found</td>
		</tr>

<%
	}
	else
	{
		for(Grievance g : L)
		{
			int tgid = g.getGid();
			String description = g.getDescription();
			String status = g.getStatus().toString();
			LocalDateTime lastUpdated = g.getLastUpdated();
			String category = g.getCategory().getName();
			String department = g.getDepartment().getName();
			String user = g.getStudent().getName();
			String employee = "Not Assigned";
			if(g.getEmployee() != null)
			{
				employee = g.getEmployee().getName();
			}
			
			String cls = "";
%>
			<tr class = "<%=cls%>">
			  <td><%=tgid%></td>
		      <td><%=description %></td>
		      <td><%=lastUpdated%></td>
		      <td><%=status %></td>
		      <td><%=category %></td>
		      <td><%=department %></td>
		      <td><%=employee %></td>
		      <td><%=user %></td>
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