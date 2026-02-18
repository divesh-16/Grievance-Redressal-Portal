<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.divesh.entities.Employee"%>  
<%@ page import="com.divesh.entities.Department"%>
<%@ page import="com.divesh.entities.Grievance"%>
<%@ page import="com.divesh.entities.Student"%>
<%@ page import="com.divesh.entities.Category"%>
<%@ page import="java.time.LocalDateTime"%>
<%@ page import="java.util.*" %>
<%
	session = request.getSession(false);
	if (session == null || session.getAttribute("admin") == null) {
	    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	    response.getWriter().write("Session expired. Please login again.");
	    return;
	}
	
	List<Department> departments = (List<Department>)session.getAttribute("departments");
	List<Category> categories = (List<Category>)session.getAttribute("categories");
	List<Employee> employees = (List<Employee>)session.getAttribute("employees");
%> 
   
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>

	<script>
    	
    	function modify(id)
    	{
    		var tr = document.getElementById(id);
    		var td = tr.getElementsByTagName("td");
    		
    		
    		var description = td[1].querySelector("input").value;
    		var userId =  td[2].querySelector("input").value;
    		var empId = td[3].querySelector("select").value;
    		var status = td[4].querySelector("select").value;
    		var categoryId = td[5].querySelector("select").value;
    		
    		
    		fetch("http://localhost:8080/Grievance-Redressal-Portal/GrievanceCRUD",
    				{
    					method:'POST',
    					 headers: {
    					        'Content-Type': 'application/x-www-form-urlencoded'
    					    },
    					body : new URLSearchParams({'id':id , 'description':description, 'status':status, 'categoryId' : categoryId, 'userId' : userId, 'empId':empId, "_method":"PUT"})
    				})
    		.then(response => response.text())
    		.then(data => 
    					{
    						if(data.trim()=="success")
    						{
    							//alert("Record is Deleted for rno : "+ttno);
    							alert("Record is Updated for ID : "+ id);
    							
    						}
    						
    						if(data.trim()=="failure")
    						{
    							alert("Failed to update ID : "+id);
    						}
    					})
    		.catch(error => console.error("MyError while Updating :",error))
    	}
    
    </script>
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
<h2 class="text-center">Grievance Update Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	

    <form class="d-flex" role="search" method="get" action="./GrievanceCRUD">
      <input type="hidden" name="__view" value="GrievanceUpdate.jsp">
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
      <th scope="col">User</th>
      <th scope="col">Assigned To</th>
      <th scope="col">Status</th>
      <th scope="col">Category</th>
      <th scope="col">Action</th>      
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
			String category = g.getCategory().getName();
			Integer userId = g.getStudent().getSid();
			String employee = "Not Assigned";
			if(g.getEmployee() != null)
			{
				employee = g.getEmployee().getName();
			}
			
			String cls = "";
%>
			
	    	<tr id="<%=tgid %>" class = "<%=cls%>">
		      <td><%=tgid %></td>
		      <td> <input type="text" value="<%=description %>" class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=userId %>"  class="form-control me-2 border-danger"/></td>
		      
		      
		      
<td>
		        <select class="form-select form-select-sm">
<% 
		if(employee.equals("Not Assigned"))
		{	
%>
			<option value="null">Not Assigned</option>
<%		
			for(Employee e : employees)
			{
%>		          
		         <option value="<%=e.getEmpId()%>"><%=e.getName()%></option>
<%
			}//for departmarts
		}
		else
		{
%>
			<option value="<%=g.getEmployee().getEmpId()%>"><%=g.getEmployee().getName()%></option>
			
<%
			for(Employee e : employees)
			{
				if(g.getEmployee().getEmpId()!= e.getEmpId())
				{
%>
				<option value="<%=e.getEmpId()%>"><%=e.getName()%></option>
<%
				}
			}
		} // else
%>
		        </select>

     		 </td>		      
		      
		      
		      
		      <td>
		        <select class="form-select form-select-sm">
		        	<option value="<%=status.toLowerCase()%>"><%=status %></option>
		        	<option value="open">Open</option>
		        	<option value="assigned">ASSIGNED</option>
		        	<option value="inprogress">In Progress</option>
		        	<option value="resolved">Resolved</option>
		        	<option value="closed">Closed</option>
		        	<option value="escalated">ESCALATED</option>
		      	</select>
     		 </td>
		      
		      <td>
		        <select class="form-select form-select-sm">
<% 
		if(category == null)
		{	
			for(Category c : categories)
			{
%>		          
		          <option value="<%=c.getCategoryId()%>"><%=c.getName()%></option>
<%
			}//for departmarts
		}
		else
		{
%>
			<option value="<%=g.getCategory().getCategoryId()%>"><%=g.getCategory().getName()%></option>
			
<%
			for(Category c : categories)
			{
				if(g.getCategory().getCategoryId()!= c.getCategoryId())
				{
%>
				<option value="<%=c.getCategoryId()%>"><%=c.getName()%></option>
<%
				}
			}
		} // else
%>
		        </select>
     		 </td>
     		 
     		 
		      <td><input type="button" value="Update" class="btn btn-primary" onclick="modify(<%=tgid %>)"></td>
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