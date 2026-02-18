<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>    
<%@ page import="com.divesh.entities.Employee"%>  
<%@ page import="com.divesh.entities.Department"%>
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
	String deptId = request.getParameter("deptId");

	if(deptId == null)
	{
		deptId="";
	}
	
	String sbtn = request.getParameter("sbtn");
	
	if(sbtn != null && sbtn.equals("Refresh"))
	{
		deptId="";
	}
	
%>

<div class="content">
<h2 class="text-center">Department Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	
	
    <form class="d-flex" role="search" method="get" action="./DepartmentCRUD">
      <input type="hidden" name="__view" value="DepartmentDisplay.jsp">
      <input class="form-control me-2" type="search" placeholder="Enter Department ID :" value="<%=deptId %>" name="deptId" aria-label="Search"/>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Search">Search</button>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Refresh">Refresh</button>
    </form>
  </div>


<!-- Table Logic -->
<div class="table-responsive mt-4" style="max-height:500px; overflow-y:auto;">
<table class="table table-striped table-bordered table-hover ">
<thead>
    <tr class="table-dark">
      <th scope="col">DeptId</th>
      <th scope="col">NAME</th>
      <th scope="col">HOD</th>
      <th scope="col">Contact</th>
    </tr>
  </thead>
  
  
<%
	List<Department> L = (List<Department>) request.getAttribute("departments");

	if(L== null || L.isEmpty())
	{
%>

		<tr>
			<td colspan="4">No Data Found</td>
		</tr>

<%
	}
	else
	{
		for(Department d : L)
		{
			int tDeptId = d.getDeptId();
			String name = d.getName();
			String hod = d.getHOD();
			String contact = d.getContact();
			String cls = "";
%>
			<tr class = "<%=cls%>">
			  <td><%=tDeptId%></td>
		      <td><%=name %></td>
		      <td><%=hod %></td>
		      <td><%=contact %></td>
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