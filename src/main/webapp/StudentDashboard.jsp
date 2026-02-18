<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file = "StudentHeader.jsp" %>
<%@page import="com.divesh.factory.CategoryServiceFactory"%>
<%@page import="com.divesh.factory.StudentServiceFactory"%>
<%@ page import="java.util.*" %>
<%@ page import="com.divesh.entities.*" %>
<%@ page import="com.divesh.service.*" %>
<%
	session = request.getSession(false);
	if (session == null || session.getAttribute("student") == null) {
	    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	    response.getWriter().write("Session expired. Please login again.");
	    return;
	}

    Student student = (Student) session.getAttribute("student");
    
    List<Grievance> grievances = (List<Grievance>)request.getAttribute("grievances");
    
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    
    
    
%>

<%
    String msg = (String) request.getAttribute("msg");
    if (msg != null) {
%>
    <script>alert("<%= msg %>");</script>
<%
    }
%>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard | Grievance Portal</title>

    
</head>

<body>


<!-- 🔹 ACTION BUTTONS -->
<div class="container my-5">
    <div class="row g-4 text-center">

        <div class="col-md-6">
            <button class="btn btn-danger w-100 action-btn"
                    onclick="location.href='ReportGrievance'">
                <i class="bi bi-exclamation-circle-fill"></i><br>
                Report a Complaint
            </button>
        </div>

        <div class="col-md-6">
            <button class="btn btn-success w-100 action-btn"
                    data-bs-toggle="modal" data-bs-target="#trackModal">
                <i class="bi bi-search"></i><br>
                Track a Complaint
            </button>
        </div>
<!-- 
        <div class="col-md-4">
            <button class="btn btn-warning w-100 action-btn"
                    onclick="location.href='sendReminder.jsp'">
                <i class="bi bi-bell-fill"></i><br>
                Send a Reminder
            </button>
        </div>
-->

    </div>
</div>


<div class="modal fade" id="trackModal" tabindex="-1">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">

            <form action="./TrackGrievance" method="get">
                <div class="modal-header bg-success text-white">
                    <h5 class="modal-title">Track Complaint</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>

                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label">Grievance ID</label>
                        <input type="number" class="form-control" name="gid" required>
                    </div>
                </div>

                <div class="modal-footer">
                    <button type="submit" class="btn btn-success">Track</button>
                </div>
            </form>

        </div>
    </div>
</div>





<!-- 🔹 USER DETAILS CARD -->
<div class="container my-4">
    <div class="card">
        <div class="card-body">
            <h4 class="text-primary mb-3">User Details</h4>

            <div class="row">
                <div class="col-md-4"><strong>Name:</strong><%=student.getName() %></div>
                <div class="col-md-4"><strong>Email:</strong> <%=student.getEmail() %></div>
                <div class="col-md-4"><strong>Address:</strong> <%=student.getAddress() %></div>
            </div>

            <div class="row mt-2">
                <div class="col-md-4"><strong>User ID:</strong><%=student.getSid() %></div>
                <div class="col-md-4"><strong>Role:</strong> User</div>
                <div class="col-md-4"><strong>Status:</strong> Active</div>
            </div>
        </div>
    </div>
</div>

<!-- 🔹 GRIEVANCE TABLE -->
<div class="container my-5 pb-5">
    <div class="card">
        <div class="card-body">
            <h4 class="text-primary mb-3">Your Grievances</h4>

            <div class="table-responsive">
                <table class="table table-bordered table-hover align-middle text-center">
                    <thead class="table-primary">
                        <tr>
                            <th>GID</th>
                            <th>Report Date</th>
                            <th>Description</th>
                            <th>Latest Action Date</th>
                            <th>Status</th>
                            <th>Category</th>
                            <th>Department</th>
                            <th>Employee Assigned</th>
                        </tr>
                    </thead>
                    <tbody>
                        <!-- Sample Row (Replace with JSTL loop) -->
<%
	if(grievances == null || grievances.isEmpty())
	{
%>

		<tr>
			<td colspan="8">No Grievance Data Found</td>
		</tr>

<%
	}
	else
	{
		for(Grievance grievance : grievances)
		{
			Integer gid = grievance.getGid();
			String description = grievance.getDescription();
			String reportDate = grievance.getDateCreated().toString();
			String latestDate = grievance.getLastUpdated().toString();
			Employee employee = grievance.getEmployee();
			String empName = "";
			if(employee!=null)
			{
				empName = employee.getName();
			}
			else
			{
				empName = "Not Assigned";
			}
			
			String category = grievance.getCategory().getName();
			String dept = grievance.getDepartment().getName();
			String status = grievance.getStatus().toString();
			
			String cls = "";
%>
			<tr class = "<%=cls%>">
			  <td><%=gid%></td>
		      <td><%=reportDate %></td>
		      <td><%=description %></td>
		      <td><%=latestDate %></td>
		      <td><%=status %></td>
		      <td><%=category %></td>
		      <td><%=dept %></td>
		      <td><%=empName %></td>
	    	</tr>
<%		
		
		}//for
	}// else
%>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<p> ${message} </p>
<footer>
    © 2025 Grievance Redressal Portal
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
