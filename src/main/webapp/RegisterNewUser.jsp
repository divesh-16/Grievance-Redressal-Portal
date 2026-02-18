<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%> 
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>New Registration</title>
</head>
<body>

<!-- Header -->
<%@ include file="Header.jsp" %>
<div class="container py-5 mt-5" style=" margin-top :100px; width :500px">
<h2 class="text-center">User Registration</h2>

<form class="mt-2" method="post" action="./RegisterUser">
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Name of User</label>
    <input type="text" name="name" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Address</label>
    <input type="text" name="address" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Email</label>
    <input type="email" name="email" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Password</label>
    <input type="text" name="password" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Aadhar NO</label>
    <input type="text" size="12" name="adhar" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Date of Birth</label>
    <input type="date" name="dob" class="form-control" required>
  </div>
  
  <div class="mb-3">
    <label for="exampleInputEmail1" class="form-label">Section</label>
    <input type="text" name="section" class="form-control" required>
  </div>
  
  <!-- Gender -->
  <div class="mb-3">
    <label class="form-label">Gender</label>

    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="male" required>
      <label class="form-check-label">Male</label>
    </div>

    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="female">
      <label class="form-check-label">Female</label>
    </div>

    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="transgender">
      <label class="form-check-label">Transgender</label>
    </div>

    <div class="form-check">
      <input class="form-check-input" type="radio" name="gender" value="other">
      <label class="form-check-label">Other</label>
    </div>
  </div>
  
  <div class="d-grid gap-2 col-6 mx-auto m-5 ">
  	<button type="submit" class="btn btn-success">Add User</button>
  </div>
</form>

</div>
<p> ${msg} </p>

</body>
</html>