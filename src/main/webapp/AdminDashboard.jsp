<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.fasterxml.jackson.databind.ObjectMapper" %>
<%@ page import="com.divesh.entities.*" %>
<%
	session = request.getSession(false);
	if (session == null || session.getAttribute("admin") == null) {
	    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	    response.getWriter().write("Session expired. Please login again.");
	    return;
	}
	
	Admin admin = (Admin) session.getAttribute("admin");
	
	
	List<Long> statusCount = (List<Long>)session.getAttribute("statusCount");
	List<String> statusLabels = (List<String> ) session.getAttribute("statusLabels");
	List<Long> deptCount = (List<Long>) session.getAttribute("deptCount");
	List<String> deptNames = (List<String>) session.getAttribute("deptNames");
	List<Long> categoryCount = (List<Long>) session.getAttribute("categoryCount");
	List<String> categoryNames = (List<String>) session.getAttribute("categoryNames");
	
	Long totalCount = statusCount.get(0);
	Long openCount = statusCount.get(1);
	Long progressCount = statusCount.get(2);
	Long resolvedCount = statusCount.get(3);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard | Grievance Portal</title>
</head>

<body>

<!-- Header -->
<%@ include file="AdminHeader.jsp" %>

<!-- Sidebar -->
<%@ include file="AdminSidebar.jsp" %>

<!-- Main Content -->
<div class="content">
    <h4 class="mb-4">Dashboard Overview</h4>

    <!-- Stat Cards -->
    <div class="row g-3">
        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body">
                    <h6>Total Grievances</h6>
                    <h3><%=totalCount %></h3>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body">
                    <h6>Open</h6>
                    <h3 class="text-danger"><%=openCount %></h3>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body">
                    <h6>In Progress</h6>
                    <h3 class="text-warning"><%=progressCount %></h3>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body">
                    <h6>Resolved</h6>
                    <h3 class="text-success"><%=resolvedCount %></h3>
                </div>
            </div>
        </div>
    </div>

    <!-- Charts Section -->
    <div class="row mt-4">
        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-body">
                    <h6>Grievances by Status</h6>
                    <canvas id="statusChart"></canvas>
                </div>
            </div>
        </div>

        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-body">
                    <h6>Grievances by Department</h6>
                    <canvas id="deptChart"></canvas>
                </div>
            </div>
        </div>
        
        
    </div>
    
<div class="row mt-4">
    <div class="col-md-12">
        <div class="card shadow-sm">
            <div class="card-body">
                <h6>Grievances by Category</h6>
                <canvas id="categoryChart"></canvas>
            </div>
        </div>
    </div>
</div>

</div>

<footer>
    © 2025 Grievance Redressal Portal
</footer>

<%
	try
	{
		ObjectMapper mapper = new ObjectMapper();
		
%>

<script>
    const statusLabels = <%= mapper.writeValueAsString(statusLabels) %>;
    const statusCounts = <%=  mapper.writeValueAsString(statusCount)%>;

    const deptLabels = <%= mapper.writeValueAsString(deptNames) %>;
    const deptCounts = <%= mapper.writeValueAsString(deptCount) %>;
    
    const categoryLabels = <%= mapper.writeValueAsString(categoryNames) %>;
    const categoryCounts = <%= mapper.writeValueAsString(categoryCount) %>;
</script>

<%
	}//try
	catch(Exception e)
	{
		e.printStackTrace();	
	}
%>
<script>
    new Chart(document.getElementById('statusChart'), {
        type: 'pie',
        data: {
            labels: statusLabels,
            datasets: [{
                data: statusCounts
            }]
        }
    });
</script>

<script>
    new Chart(document.getElementById('deptChart'), {
        type: 'bar',
        data: {
            labels: deptLabels,
            datasets: [{
                label: 'Total Grievances',
                data: deptCounts
            }]
        }
    });
</script>

<script>
    new Chart(document.getElementById('categoryChart'), {
        type: 'bar',
        data: {
            labels: categoryLabels,
            datasets: [{
                label: 'Total Grievances',
                data: categoryCounts
            }]
        }
    });
</script>




</body>
</html>
