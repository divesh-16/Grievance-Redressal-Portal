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
<h2 class="text-center">Employee Information</h2>

<form class="mt-2" method="post" action="./EmployeeCRUD">
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Name of Employee</label>
    <input type="text" name="name" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Address</label>
    <input type="text" name="address" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Email</label>
    <input type="email" name="email" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Password</label>
    <input type="text" name="password" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Aadhar NO</label>
    <input type="number" name="adhar" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Date of Birth</label>
    <input type="date" name="dob" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Section</label>
    <input type="text" name="section" class="form-control" required>
  </div>
  
  <!-- Gender -->
  <div class="mb-3" style="display: inline-block; margin-left:25vw;" >
    <label class="form-label">Gender</label>

    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="male" required>
      <label class="form-check-label">Male</label>
    </div>

    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="female">
      <label class="form-check-label">Female</label>
    </div>

    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="transgender">
      <label class="form-check-label">Transgender</label>
    </div>
    
    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="other">
      <label class="form-check-label">Other</label>
    </div>
    </div>
    
    <div class="mb-3" style="display:inline-block; margin-left: 10vw;">
    <label class="form-label">Department</label>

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
	<div class="form-check">
      <input class="form-check-input" type="radio" name="deptId" value="0" required>
      <label class="form-check-label">Non</label>
    </div>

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