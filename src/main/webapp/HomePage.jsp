<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file = "Header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Grievance Redressal Portal</title>
</head>

<body>

<!-- 🔹 MAIN ACTION BUTTONS -->
<div class="container my-5">
    <div class="row g-4 text-center">

        <div class="col-md-6">
            <button class="btn btn-danger w-100 action-btn"
                    onclick="location.href='StudentLogin.jsp'">
                <i class="bi bi-exclamation-circle-fill"></i><br>
                Report a Complaint
            </button>
        </div>

        <div class="col-md-6">
            <button class="btn btn-success w-100 action-btn"
                    onclick="location.href='StudentLogin.jsp'">
                <i class="bi bi-search"></i><br>
                Track a Complaint
            </button>
        </div>

<!--
        <div class="col-md-4">
            <button class="btn btn-warning w-100 action-btn"
                    onclick="location.href='StudentLogin.jsp'">
                <i class="bi bi-bell-fill"></i><br>
                Send a Reminder
            </button>
        </div>
        
-->
    </div>
</div>

<!-- 🔹 ABOUT US CARD -->
<div class="container my-5" id="about">
    <div class="card about-card">
        <div class="card-body p-4">
            <h3 class="card-title text-primary mb-3">About Us</h3>
            <p class="card-text fs-5">
                The <strong>Grievance Redressal Portal</strong> is a centralized platform designed
                to help citizens register complaints, track grievance status, and ensure
                transparent and efficient resolution.
            </p>
            <p class="card-text">
                Our goal is to provide a <strong>simple, fast, and accountable</strong> system
                where users can interact with concerned departments and receive timely responses.
            </p>
        </div>
    </div>
</div>



</body>
</html>
