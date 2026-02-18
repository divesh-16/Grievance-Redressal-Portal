<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="java.time.ZoneId" %>
<%@ page import="com.divesh.constants.Status" %>

<!DOCTYPE html>
<html>
<head>
<title>SLA Monitor</title>

<style>
    .sla-within  { background-color: #d1e7dd; }
    .sla-near    { background-color: #fff3cd; }
    .sla-breach  { background-color: #f8d7da; }
</style>
</head>

<body class="bg-light">


<!-- Header -->
<%@ include file="AdminHeader.jsp" %>

<!-- Sidebar -->
<%@ include file="AdminSidebar.jsp" %>

<div class="content">
    <h3 class="text-center mb-4">📊 Grievance SLA Monitor</h3>
    
    <div class="row mb-4 text-center">
    <div class="col-md-3">
        <div class="card shadow-sm">
            <div class="card-body">
                <h6>Total Grievances</h6>
                <h4 id="totalCount">0</h4>
            </div>
        </div>
    </div>

    <div class="col-md-3">
        <div class="card shadow-sm bg-success text-white">
            <div class="card-body">
                <h6>Within SLA</h6>
                <h4 id="withinCount">0</h4>
            </div>
        </div>
    </div>

    <div class="col-md-3">
        <div class="card shadow-sm bg-warning">
            <div class="card-body">
                <h6>Near Breach</h6>
                <h4 id="nearCount">0</h4>
            </div>
        </div>
    </div>

    <div class="col-md-3">
        <div class="card shadow-sm bg-danger text-white">
            <div class="card-body">
                <h6>SLA Breached</h6>
                <h4 id="breachCount">0</h4>
            </div>
        </div>
    </div>
</div>
    

    <div class="table-responsive mt-4" style="max-height:500px; overflow-y:auto;">
        <table class="table table-bordered table-hover align-middle">
            <thead class="table-dark">
                <tr>
                    <th>Grievance ID</th>
                    <th>Description</th>
                    <th>Employee</th>
                    <th>Status</th>
                    <th>Created On</th>
                    <th>SLA Deadline</th>
                    <th>Time Left</th>
                    <th>SLA Status</th>
                </tr>
            </thead>

            <tbody id="slaTable">
            <%
                List<Object[]> slaList = (List<Object[]>) request.getAttribute("slaList");

                if (slaList != null) {
                    for (Object[] row : slaList) 
                    {
                    	if((Status) row[3] != Status.RESOLVED)
                    	{
                    		
                    	
                        Integer gid = (Integer) row[0];
                        String desc = (String) row[1];
                        LocalDateTime created = (LocalDateTime) row[2];
                        Status status = (Status) row[3];
                        String empName = (String) row[4];
                        Integer slaHours = (Integer) row[5];
                        long createdMillis =
                                 created.atZone(ZoneId.systemDefault())
                                       .toInstant()
                                       .toEpochMilli();
            %>
                <tr class="sla-row" data-created="<%= createdMillis %>" data-sla-hours="<%= slaHours %>">
                    <td><%= gid %></td>
                    <td><%= desc %></td>
                    <td><%= (empName != null ? empName : "Unassigned") %></td>
                    <td><%= status %></td>
                    <td><%= created %></td>
                    <td class="sla-deadline"></td>
                    <td class="sla-time"></td>
                    <td class="sla-status fw-bold"></td>
                </tr>
            <%
                    	}
                    }
                }
            %>
            </tbody>
        </table>
    </div>
</div>

<script>
function updateSLA() {

    let total = 0, within = 0, near = 0, breach = 0;

    document.querySelectorAll(".sla-row").forEach(row => {

        total++;

        const createdTime = parseInt(row.dataset.created);
        const slaHours = parseInt(row.dataset.slaHours);

        const deadline = createdTime + (slaHours * 60 * 60 * 1000);
        const now = new Date().getTime();
        const diff = deadline - now;

        row.querySelector(".sla-deadline").innerText =
            new Date(deadline).toLocaleString();

        let statusText = "";
        let rowClass = "";
        let timeText = "";

        if (diff < 0) {
            rowClass = "sla-breach";
            statusText = "🔴 SLA Breached";
            timeText = Math.abs(Math.floor(diff / (60*60*1000))) + " hrs overdue";
            breach++;
        }
        else if (diff <= (2 * 60 * 60 * 1000)) {
            rowClass = "sla-near";
            statusText = "🟡 Near Breach";
            timeText = Math.floor(diff / (60*1000)) + " mins left";
            near++;
        }
        else {
            rowClass = "sla-within";
            statusText = "🟢 Within SLA";
            timeText = Math.floor(diff / (60*60*1000)) + " hrs left";
            within++;
        }

        row.classList.remove("sla-within","sla-near","sla-breach");
        row.classList.add(rowClass);

        row.querySelector(".sla-time").innerText = timeText;
        row.querySelector(".sla-status").innerText = statusText;
    });

    // Update dashboard counters
    document.getElementById("totalCount").innerText = total;
    document.getElementById("withinCount").innerText = within;
    document.getElementById("nearCount").innerText = near;
    document.getElementById("breachCount").innerText = breach;
}

// Initial load
updateSLA();

// Auto refresh every minute
setInterval(updateSLA, 60000);
</script>



</body>
</html>
