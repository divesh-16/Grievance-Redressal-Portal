<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.divesh.entities.*" %>
<%@ include file = "StudentHeader.jsp" %>

<%
    session = request.getSession(false);
    if (session == null || session.getAttribute("student") == null) {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.getWriter().write("Session expired. Please login again.");
        return;
    }

    Student student = (Student) session.getAttribute("student");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
%>

<%
    Grievance grievance = (Grievance) request.getAttribute("grievance");
    List<GrievanceAttachments> attachments = (List<GrievanceAttachments>) request.getAttribute("attachments");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Track Grievance | Grievance Redressal Portal</title>

    <style>
        body {
            background-color: #f8f9fa;
        }

        .card-header {
            background: linear-gradient(135deg, #0d6efd, #084298);
            color: white;
        }

        .status-badge {
            font-size: 0.9rem;
            padding: 6px 12px;
        }

        .table th {
            white-space: nowrap;
        }

        .attachment-card:hover {
            transform: scale(1.02);
            transition: 0.3s;
        }
    </style>
</head>

<body>


<!-- 🔹 MAIN CONTENT -->
<div class="container my-5 pb-5">

    <!-- Grievance Details -->
    <div class="card shadow mb-4">
        <div class="card-header">
            <h5 class="mb-0">
                <i class="bi bi-search"></i> Track Grievance Details
            </h5>
        </div>

        <div class="card-body table-responsive">
            <table class="table table-bordered table-hover align-middle">
                <tbody>
                <tr>
                    <th>Grievance ID</th>
                    <td><%= grievance.getGid()%></td>
                </tr>
                <tr>
                    <th>Date Created</th>
                    <td><%= grievance.getDateCreated()%></td>
                </tr>
                <tr>
                    <th>Description</th>
                    <td><%= grievance.getDescription() %></td>
                </tr>
                <tr>
                    <th>Last Updated</th>
                    <td><%= grievance.getLastUpdated() %></td>
                </tr>
                <tr>
                    <th>Status</th>
                    <td>
                        <span class="badge bg-info status-badge">
                            <%= grievance.getStatus().toString() %>
                        </span>
                    </td>
                </tr>
                <tr>
                    <th>Category Name</th>
                    <td><%= grievance.getCategory().getName() %></td>
                </tr>
                <tr>
                    <th>Department Name </th>
                    <td><%= grievance.getDepartment().getName() %></td>
                </tr>
                <tr>
                <% 
                	Employee employee = grievance.getEmployee();
                	String empName = "";
                	if(employee != null)
                	{
                		empName = employee.getName();
                	}
                	else
                	{
                		empName = "Not Assigned";
                	}
                
                %>
                    <th>Employee Name</th>
                    <td><%= empName %></td>
                </tr>
                <tr>
                    <th>Student Name</th>
                    <td><%= grievance.getStudent().getName() %></td>
                </tr>
                </tbody>
            </table>
        </div>
    </div>

    <!-- 🔹 Attachments Section -->
    <div class="card shadow">
        <div class="card-header">
            <h5 class="mb-0">
                <i class="bi bi-paperclip"></i> Grievance Attachments
            </h5>
        </div>

        <div class="card-body">
            <div class="row">
                <%
                    if (attachments != null && !attachments.isEmpty()) {
                        for (GrievanceAttachments att : attachments) {
                %>
                <div class="col-md-4 col-sm-6 mb-3">
                    <div class="card attachment-card h-100 shadow-sm">
                        <div class="card-body text-center">
                            <i class="bi bi-file-earmark-text fs-1 text-primary"></i>
                            <p class="mt-2 fw-semibold text-truncate">
                                <%= att.getFileName() %>
                            </p>
                            <a href="./DownloadAttachment?id=<%= att.getId() %>"
                               class="btn btn-outline-primary btn-sm">
                                <i class="bi bi-download"></i> Download
                            </a>
                        </div>
                    </div>
                </div>
                <%
                        }
                    } else {
                %>
                <div class="col-12 text-center text-muted">
                    <i class="bi bi-info-circle"></i> No attachments uploaded
                </div>
                <%
                    }
                %>
            </div>
        </div>
    </div>

</div>

<footer>
    © 2025 Grievance Redressal Portal
</footer>
</body>
</html>
