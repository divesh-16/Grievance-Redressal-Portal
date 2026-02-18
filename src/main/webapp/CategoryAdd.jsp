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
	
	List<Department> departments = (List<Department>)session.getAttribute("departments");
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
<div class="content">
<h2 class="text-center">Add Category</h2>

<form class="mt-2" method="post" action="./CategoryCRUD">
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Name of Category</label>
    <input type="text" name="name" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">SLA Hours</label>
    <input type="text" name="slaHours" class="form-control" required>
  </div>
  
  <div class="mb-3" style="display:inline-block; margin-left: 25vw;">
    <label class="form-label">Department Of Category</label>

<% 
	for(Department dept: departments)
	{
%>
    <div class="form-check">
      <input class="form-check-input" type="radio" name="deptId" value="<%=dept.getDeptId() %>" required>
      <label class="form-check-label"><%=dept.getName()%></label>
    </div>
<%
	}
%>  
	</div>
  
  <div class="d-grid gap-2 col-6 mx-auto mt-5">
  	<button type="submit" class="btn btn-success">Add User</button>
  </div>
</form>

</div>
<p> ${msg} </p>


<footer>
    © 2025 Grievance Redressal Portal
</footer>

</body>
</html>