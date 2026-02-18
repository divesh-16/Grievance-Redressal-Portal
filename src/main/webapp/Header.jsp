<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Grievance Redressal Portal</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(120deg, #f8f9fa, #e9ecef);
            min-height: 100vh;
        }

        .action-btn {
            height: 150px;
            font-size: 1.4rem;
            font-weight: 600;
            transition: all 0.3s ease-in-out;
            border-radius: 15px;
        }

        .action-btn:hover {
            transform: translateY(-8px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }

        .about-card {
            border-radius: 15px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.1);
        }

        .navbar-brand {
            font-weight: 700;
            letter-spacing: 1px;
        }
        
        html, body {
	    	height: 100%;
		}
		
		body {
		    display: flex;
		    flex-direction: column;
		}
		
		/* Footer Styling */
    footer {
      background-color: #333;
      color: #fff;
      padding: 15px;
      text-align: center;
      position: fixed;
      width: 100%;
      bottom: 0;
      font-size: 0.9em;
    }
    </style>
</head>

<body>

<!-- 🔹 NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary sticky-top">
    <div class="container">
        <a class="navbar-brand" href="#">Grievance Portal</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link active" href="HomePage.jsp">Home</a>
                </li>
            
                <!-- 🔹 LOGIN DROPDOWN -->
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                        Login
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end">
                        <li><a class="dropdown-item" href="StudentLogin.jsp">User Login</a></li>
                        <li><a class="dropdown-item" href="EmployeeLogin.jsp">Employee Login</a></li>
                        <li><a class="dropdown-item" href="AdminLogin.jsp">Admin Login</a></li>
                    </ul>
                </li>
                
                <li class="nav-item">
                    <a class="nav-link active" href="RegisterNewUser.jsp">Sign Up</a>
                </li>
            </ul>
        </div>
    </div>
</nav>



<!-- 🔹 FOOTER -->
<footer class="bg-primary text-white text-center py-3 mt-auto ">
    © 2025 Grievance Redressal Portal | All Rights Reserved
</footer>

<!-- Bootstrap 5 JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
