<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.divesh.entities.Department" %>
<%@ page import="java.util.*" %>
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

	<script>
    	
    	function modify(id)
    	{
    		var tr = document.getElementById(id);
    		var td = tr.getElementsByTagName("td");
    		
    		
    		var name = td[1].querySelector("input").value;
    		var hod =  td[2].querySelector("input").value;
    		var contact = td[3].querySelector("input").value;

    		
    		fetch("http://localhost:8080/Grievance-Redressal-Portal/DepartmentCRUD",
    				{
    					method:'POST',
    					 headers: {
    					        'Content-Type': 'application/x-www-form-urlencoded'
    					    },
    					body : new URLSearchParams({'id':id , 'name':name, 'hod':hod, 'contact' : contact,"_method":"PUT"})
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
<h2 class="text-center">Department Update Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	

    <form class="d-flex" role="search" method="get" action="./DepartmentCRUD">
      <input type="hidden" name="__view" value="DepartmentUpdate.jsp">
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
      <th scope="col">EID</th>
      <th scope="col">NAME</th>
      <th scope="col">HOD</th>
      <th scope="col">Contact</th> 
      <th scope="col">Action</th>   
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
			
	    	<tr id="<%=tDeptId %>" class = "<%=cls%>">
		      <td><%=tDeptId %></td>
		      <td> <input type="text" value="<%=name %>" class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=hod %>"  class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=contact %>"  class="form-control me-2 border-danger"/></td>
		      <td><input type="button" value="Update" class="btn btn-primary" onclick="modify(<%=tDeptId %>)"></td>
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