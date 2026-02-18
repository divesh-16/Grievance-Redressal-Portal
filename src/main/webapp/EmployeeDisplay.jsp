<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %> 
<%@ page import="java.time.LocalDate" %>   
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
	String eid = request.getParameter("sid");

	if(eid == null)
	{
		eid="";
	}
	
	String sbtn = request.getParameter("sbtn");
	
	if(sbtn != null && sbtn.equals("Refresh"))
	{
		eid="";
	}
	
%>

<div class="content">
<h2 class="text-center">Employee Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	
	
    <form class="d-flex" role="search" method="get" action="./EmployeeCRUD">
      <input type="hidden" name="__view" value="EmployeeDisplay.jsp">
      <input class="form-control me-2" type="search" placeholder="Enter Employee ID :" value="<%=eid %>" name="eid" aria-label="Search"/>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Search">Search</button>
      <button class="btn btn-outline-success me-2" type="submit" name="sbtn" value="Refresh">Refresh</button>
    </form>
  </div>


<!-- Table Logic -->
<div class="table-responsive mt-4" style="max-height:500px; overflow-y:auto;">
<table class="table table-striped table-bordered table-hover ">
<thead>
    <tr class="table-dark">
      <th scope="col">EID</th>
      <th scope="col">NAME</th>
      <th scope="col">Address</th>
      <th scope="col">Email</th>
      <th scope="col">Password</th>
      <th scope="col">Department</th>
      <th scope="col">Adhar</th>
      <th scope="col">Gender</th>
      <th scope="col">BirthDate</th>
      <th scope="col">Section</th>
    </tr>
  </thead>
  
  
<%
	List<Employee> L = (List<Employee>) request.getAttribute("employees");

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
		for(Employee e : L)
		{
			int teid = e.getEmpId();
			String name = e.getName();
			String address = e.getAddress();
			String email = e.getEmail();
			String password = e.getPassword();
			String adhar = e.getAdhar();
			LocalDate dob = e.getDob();
			String section = e.getSection();
			String gender = e.getGender();
			Department d = e.getDepartment();
			String dept = "Not Assigned";
			if(d != null)
			{
				dept = d.getName();
			}
			
			String cls = "";
%>
			<tr class = "<%=cls%>">
			  <td><%=teid%></td>
		      <td><%=name %></td>
		      <td><%=address %></td>
		      <td><%=email %></td>
		      <td><%=password %></td>
		      <td><%=dept %></td>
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