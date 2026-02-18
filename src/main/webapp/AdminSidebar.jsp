<div class="position-fixed top-0 start-0 bg-white shadow"
     style="width:250px; height:100vh; margin-top:56px;">

    <ul class="nav flex-column p-3">

        <!-- Dashboard -->
        <li class="nav-item">
            <a class="nav-link active" href="AdminDashboard.jsp">
                <i class="bi bi-speedometer2"></i> Dashboard
            </a>
        </li>

        <!-- Grievances -->
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                <i class="bi bi-exclamation-circle"></i> Grievances
            </a>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="GrievanceDisplay.jsp">Display</a></li>
                <li><a class="dropdown-item" href="GrievanceAdd.jsp">Add</a></li>
                <li><a class="dropdown-item" href="GrievanceUpdate.jsp">Update</a></li>
                <li><a class="dropdown-item text-danger" href="GrievanceDelete.jsp">Delete</a></li>
            </ul>
        </li>

        <!-- Departments -->
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                <i class="bi bi-diagram-3"></i> Departments
            </a>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="DepartmentDisplay.jsp">Display</a></li>
                <li><a class="dropdown-item" href="DepartmentAdd.jsp">Add</a></li>
                <li><a class="dropdown-item" href="DepartmentUpdate.jsp">Update</a></li>
                <li><a class="dropdown-item text-danger" href="DepartmentDelete.jsp">Delete</a></li>
            </ul>
        </li>

        <!-- Categories -->
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                <i class="bi bi-tags"></i> Categories
            </a>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="CategoryDisplay.jsp">Display</a></li>
                <li><a class="dropdown-item" href="CategoryAdd.jsp">Add</a></li>
                <li><a class="dropdown-item" href="CategoryUpdate.jsp">Update</a></li>
                <li><a class="dropdown-item text-danger" href="CategoryDelete.jsp">Delete</a></li>
            </ul>
        </li>

        <!-- Employees -->
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                <i class="bi bi-people"></i> Employees
            </a>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="EmployeeDisplay.jsp">Display</a></li>
                <li><a class="dropdown-item" href="EmployeeAdd.jsp">Add</a></li>
                <li><a class="dropdown-item" href="EmployeeUpdate.jsp">Update</a></li>
                <li><a class="dropdown-item text-danger" href="EmployeeDelete.jsp">Delete</a></li>
            </ul>
        </li>

        <!-- Students -->
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                <i class="bi bi-mortarboard"></i> Users
            </a>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="UserDisplay.jsp">Display</a></li>
                <li><a class="dropdown-item" href="UserAdd.jsp">Add</a></li>
                <li><a class="dropdown-item" href="UserUpdate.jsp">Update</a></li>
                <li><a class="dropdown-item text-danger" href="UserDelete.jsp">Delete</a></li>
            </ul>
        </li>

        <!-- SLA Monitor -->
        <li class="nav-item">
            <a class="nav-link" href="./SLAMonitor">
                <i class="bi bi-alarm"></i> SLA Monitor
            </a>
        </li>
        
        <!-- Reports -->
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" data-bs-toggle="dropdown">
                <i class="bi bi-mortarboard"></i> Download Reports
            </a>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item text-success" href="MasterReport.jsp">Master Report</a></li>
                <li><a class="dropdown-item text-success" href="SLAReport.jsp">Grievance SLA Report</a></li>
                <li><a class="dropdown-item text-success" href="EmployeePerformanceReport.jsp">Employee Performance Report</a></li>
            
            </ul>
        </li>

    </ul>
</div>
