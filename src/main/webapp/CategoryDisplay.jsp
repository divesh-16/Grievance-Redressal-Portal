<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %> 
<%@ page import="java.time.LocalDate" %>   
<%@ page import="com.divesh.entities.Category"%>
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
	String cid = request.getParameter("cid");

	if(cid == null)
	{
		cid="";
	}
	
	String sbtn = request.getParameter("sbtn");
	
	if(sbtn != null && sbtn.equals("Refresh"))
	{
		cid="";
	}
	
%>

<div class="content">
<h2 class="text-center">Category Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	
	
    <form class="d-flex" role="search" method="get" action="./CategoryCRUD">
      <input type="hidden" name="__view" value="CategoryDisplay.jsp">
      <input class="form-control me-2" type="search" placeholder="Enter Category ID :" value="<%=cid %>" name="sid" aria-label="Search"/>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Search">Search</button>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Refresh">Refresh</button>
    </form>
  </div>


<!-- Table Logic -->
<div class="table-responsive mt-4" style="max-height:500px; overflow-y:auto;">
<table class="table table-striped table-bordered table-hover ">
<thead>
    <tr class="table-dark">
      <th scope="col">CID</th>
      <th scope="col">NAME</th>
      <th scope="col">SLA Hours</th>
      <th scope="col">Department</th>
    </tr>
  </thead>
  
  
<%
	List<Category> L = (List<Category>) request.getAttribute("categories");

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
		for(Category c : L)
		{
			int tsid = c.getCategoryId();
			String name = c.getName();
			Integer slaHours = c.getSlaHours();
			String dept = c.getDepartment().getName();
			
			
			String cls = "";
%>
			<tr class = "<%=cls%>">
			  <td><%=tsid%></td>
		      <td><%=name %></td>
		      <td><%=slaHours %></td>
		      <td><%=dept %></td>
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