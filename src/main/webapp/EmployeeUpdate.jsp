<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.divesh.entities.Employee" %>
<%@ page import="com.divesh.entities.Department" %>
<%@ page import="java.time.LocalDate" %> 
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
    		var address =  td[2].querySelector("input").value;
    		var email = td[3].querySelector("input").value;
    		var password = td[4].querySelector("input").value;
    		var adhar = td[5].querySelector("input").value;
    		var gender =  td[6].querySelector("input").value;
    		var dob = td[7].querySelector("input").value;
    		var section = td[8].querySelector("input").value;
    		var deptId = td[9].querySelector("select").value;

    		
    		fetch("http://localhost:8080/Grievance-Redressal-Portal/EmployeeCRUD",
    				{
    					method:'POST',
    					 headers: {
    					        'Content-Type': 'application/x-www-form-urlencoded'
    					    },
    					body : new URLSearchParams({'id':id , 'name':name, 'address':address, 'email' : email, 'password' : password, 'adhar':adhar, 'gender':gender, 'dob' : dob, 'section' : section,'deptId' : deptId,"_method":"PUT"})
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
	String eid = request.getParameter("eid");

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
<h2 class="text-center">Employee Update Information</h2>

<!-- Search Logic -->
<div class="container-fluid mt-3 d-flex justify-content-end">
	

    <form class="d-flex" role="search" method="get" action="./EmployeeCRUD">
      <input type="hidden" name="__view" value="EmployeeUpdate.jsp">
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
      <th scope="col">Adhar</th>
      <th scope="col">Gender</th>
      <th scope="col">BirthDate</th>
      <th scope="col">Section</th>
      <th scope="col">Department</th>
      <th scope="col">Action</th>      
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
			
			
			String cls = "";
%>
			
	    	<tr id="<%=teid %>" class = "<%=cls%>">
		      <td><%=teid %></td>
		      <td> <input type="text" value="<%=name %>" class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=address %>"  class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=email %>"  class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=password %>"  class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=adhar %>" class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=gender %>"  class="form-control me-2 border-danger"/></td>
		      <td> <input type="date" value="<%=dob %>"  class="form-control me-2 border-danger"/></td>
		      <td> <input type="text" value="<%=section %>"  class="form-control me-2 border-danger"/></td>
		      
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
		      <td><input type="button" value="Update" class="btn btn-primary" onclick="modify(<%=teid %>)"></td>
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