<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.divesh.entities.Grievance" %>
<%@ page import="com.divesh.entities.Employee" %>
<%
	session = request.getSession(false);
	if (session == null || session.getAttribute("employee") == null) {
	    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	    response.getWriter().write("Session expired. Please login again.");
	    return;
	}
	
	Employee employee = (Employee) session.getAttribute("employee");
	
	List<Grievance> grievances = (List<Grievance>) session.getAttribute("grievances");
	Long totalCount = (Long) session.getAttribute("totalCount");
	Long resolvedCount = (Long) session.getAttribute("resolvedCount");
	Long breachedCount = (Long) session.getAttribute("breachedCount");
	Long pendingCount = (Long) session.getAttribute("pendingCount");
	
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Dashboard</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    .card-counter {
        border-radius: 10px;
        padding: 20px;
        color: #fff;
    }
    .bg-pending { background: #f0ad4e; }
    .bg-resolved { background: #5cb85c; }
    .bg-breached { background: #d9534f; }
</style>
</head>

<body class="bg-light">
<!-- Header -->
<%@ include file="EmployeeHeader.jsp" %>
<div class="container-fluid p-4">

    <!-- HEADER -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3>👨‍💼 Officer Dashboard</h3>
    </div>

    <!-- SUMMARY CARDS -->
    <div class="row mb-4">
        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card-counter bg-primary">
                <h6>Total Assigned</h6>
                <h3><%=totalCount %></h3>
            </div>
        </div>

        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card-counter bg-pending">
                <h6>Pending</h6>
                <h3><%=pendingCount %></h3>
            </div>
        </div>

        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card-counter bg-resolved">
                <h6>Resolved</h6>
                <h3><%=resolvedCount %></h3>
            </div>
        </div>

        <div class="col-md-3 col-sm-6 mb-3">
            <div class="card-counter bg-breached">
                <h6>SLA Breached</h6>
                <h3><%=breachedCount %></h3>
            </div>
        </div>
    </div>

    

    <!-- GRIEVANCE TABLE -->
    <div class="card">
        <div class="card-header bg-dark text-white">
            Assigned Grievances
        </div>
        <div class="card-body table-responsive">
            <table class="table table-bordered table-hover align-middle">
                <thead class="table-secondary">
                    <tr>
                        <th>ID</th>
                        <th>Student</th>
                        <th>Description</th>
                        <th>Category</th>
                        <th>Status</th>
                        <th>Created</th>
                        <th>SLA</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    ;
                    if(grievances != null && !grievances.isEmpty()) {
                        for(Grievance g : grievances) {
                %>
                    <tr>
                        <td><%= g.getGid() %></td>
                        <td><%= g.getStudent().getName() %></td>
                        <td><%= g.getDescription() %></td>
                        <td><%= g.getCategory().getName() %></td>
                        <td>
                            <span class="badge bg-info"><%= g.getStatus() %></span>
                        </td>
                        <td><%= g.getDateCreated() %></td>
                        <td>
                            <%= g.getCategory().getSlaHours() %> hrs
                        </td>
                        <td>
                            <button class="btn btn-sm btn-primary"
                                    data-bs-toggle="modal"
                                    data-bs-target="#actionModal"
                                    onclick="setGrievance(<%= g.getGid()%>)">
                                Take Action
                            </button>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="7" class="text-center">No grievances found</td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>

</div>

<!-- ACTION MODAL -->
<div class="modal fade" id="actionModal" tabindex="-1">
    <div class="modal-dialog">
        <form method="post" action="./TakeGrievanceAction">
            <div class="modal-content">
                <div class="modal-header">
                    <h5>Update Grievance</h5>
                    <button class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <input type="hidden" name="gid" id="gid">

                    <label>Status</label>
                    <select name="status" class="form-select mb-2" required>
                        <option value="IN_PROGRESS">IN_PROGRESS</option>
                        <option value="RESOLVED">RESOLVED</option>
                        <option value="CLOSED">CLOSED</option>
                        <option value="REJECTED">REJECTED</option>
                    </select>

                    <label>Remark</label>
                    <textarea name="remark" class="form-control" required></textarea>
                </div>
                <div class="modal-footer">
                    <button class="btn btn-success">Save</button>
                </div>
            </div>
        </form>
    </div>
</div>

<p> ${msg} </p>
<footer>
    © 2025 Grievance Redressal Portal
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
function setGrievance(id) {
    document.getElementById("gid").value = id;
}
</script>

</body>
</html>
