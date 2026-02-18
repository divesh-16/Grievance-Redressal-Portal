<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>  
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
<div class="content">
<h2 class="text-center">Add Department</h2>

<form class="mt-2" method="post" action="./DepartmentCRUD">
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Name of Department</label>
    <input type="text" name="name" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">HOD of Department</label>
    <input type="text" name="hod" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Contact</label>
    <input type="text" name="contact" class="form-control" required>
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