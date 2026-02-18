<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.divesh.entities.Category" %>
<%@ page import="com.divesh.entities.Department" %> 
<%@ page import="java.util.*" %>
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

	<script>
    	
    	function modify(id)
    	{
    		var tr = document.getElementById(id);
    		var td = tr.getElementsByTagName("td");
    		
    		
    		var name = td[1].querySelector("input").value;
    		var slaHours = td[2].querySelector("input").value;
    		var deptId = td[3].querySelector("select").value;

    		
    		fetch("http://localhost:8080/Grievance-Redressal-Portal/CategoryCRUD",
    				{
    					method:'POST',
    					 headers: {
    					        'Content-Type': 'application/x-www-form-urlencoded'
    					    },
    					body : new URLSearchParams({'id':id , 'name':name, 'deptId':deptId , 'slaHours':slaHours, "_method":"PUT"})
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
<h2 class="text-center">Category Update Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	

    <form class="d-flex" role="search" method="get" action="./CategoryCRUD">
      <input type="hidden" name="__view" value="CategoryUpdate.jsp">
      <input class="form-control me-2" type="search" placeholder="Enter Category ID :" value="<%=cid %>" name="cid" aria-label="Search"/>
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
      <th scope="col">SLA Hours</th>
      <th scope="col">Department</th>
      <th scope="col">Action</th>      
    </tr>
  </thead>
<%
	List<Category> L = (List<Category>) request.getAttribute("categories");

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
		for(Category c : L)
		{
			int tcid = c.getCategoryId();
			String name = c.getName();
			Integer slaHours = c.getSlaHours();
			Department d = c.getDepartment();
			
			
			String cls = "";
%>
			
	    	<tr id="<%=tcid %>" class = "<%=cls%>">
		      <td><%=tcid %></td>
		      <td> <input type="text" value="<%=name %>" class="form-control me-2 border-danger"/></td>
		       <td> <input type="text" value="<%=slaHours %>" class="form-control me-2 border-danger"/></td>
		      <td>
		        <select class="form-select form-select-sm">
<% 
		if(d == null)
		{	
			for(Department dept : departments)
			{
%>		          
		          <option value="<%=dept.getDeptId()%>"><%=dept.getName()%></option>
<%
			}//for departmarts
		}
		else
		{
%>
			<option value="<%=d.getDeptId()%>"><%=d.getName()%></option>
			
<%
			for(Department dept : departments)
			{
				if(dept.getDeptId()!= d.getDeptId())
				{
%>
				<option value="<%=dept.getDeptId()%>"><%=dept.getName()%></option>
<%
				}
			}
		} // else
%>
		        </select>

     		 </td>
		      <td><input type="button" value="Update" class="btn btn-primary" onclick="modify(<%=tcid %>)"></td>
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