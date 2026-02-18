<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Adding to Batch</title>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard | Grievance Portal</title>

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f9;
        }
        .content {
            margin-left: 250px;
            padding: 20px;
        }
 
	    body {
	        background: linear-gradient(120deg, #f8f9fa, #e9ecef);
	        min-height: 100vh;
	        display: flex;
	        flex-direction: column;
	    }
	
	    /* 🔹 ACTION BUTTONS */
	    .action-btn {
	        height: 150px;
	        font-size: 1.3rem;
	        font-weight: 600;
	        border-radius: 15px;
	        transition: all 0.3s ease-in-out;
	    }
	
	    .action-btn:hover {
	        transform: translateY(-8px);
	        box-shadow: 0 10px 25px rgba(0,0,0,0.2);
	    }
	
	    .navbar-brand {
	        font-weight: 700;
	        letter-spacing: 1px;
	    }
	
	    footer {
	        background-color: #0d6efd;
	        color: white;
	        text-align: center;
	        padding: 12px;
	        margin-top: auto;   /* ✅ pushes footer down */
	        font-size: 0.9em;
	    }
</style>
</head>

<!-- 🔹 NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary sticky-top">
    <div class="container">
        <a class="navbar-brand" href="HomePage.jsp">Grievance Portal</a>

        <button class="navbar-toggler" type="button"
                data-bs-toggle="collapse"
                data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="HomePage.jsp">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link text-warning fw-semibold"
                       href="./StudentLogout">Logout</a>
                </li>
            </ul>
        </div>
    </div>
</nav>
<body>
  
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

</body>
</html>
