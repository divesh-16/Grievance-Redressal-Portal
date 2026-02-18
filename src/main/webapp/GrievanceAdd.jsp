<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="java.util.*" %> 
<%@ page import="java.time.LocalDate" %>   
<%@ page import="com.divesh.entities.Employee"%>  
<%@ page import="com.divesh.entities.Department"%>
<%@ page import="com.divesh.entities.Category"%> 
<%
	session = request.getSession(false);
	if (session == null || session.getAttribute("admin") == null) {
	    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	    response.getWriter().write("Session expired. Please login again.");
	    return;
	}
	
	List<Department> departments = (List<Department>)session.getAttribute("departments");
	List<Category> categories = (List<Category>)session.getAttribute("categories");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Report Grievance</title>

<style>
    /* ❗ DO NOT TOUCH NAVBAR / FOOTER SIZES */

    body {
        background: linear-gradient(135deg, #eef2f7, #ffffff);
        color: #212529;
    }

    /* 🔹 FORM VISIBILITY ENHANCEMENTS */
    .form-card {
        border-radius: 20px;
        box-shadow: 0 12px 30px rgba(0,0,0,0.15);
        border-left: 8px solid #0d6efd;
    }

    .form-title {
        font-size: 2rem;
        font-weight: 700;
    }

    .form-description {
        font-size: 1.1rem;
        color: #495057;
    }

    label {
        font-size: 1.15rem;
        font-weight: 600;
    }

    textarea {
        font-size: 1.1rem;
        padding: 14px;
    }

    .form-check {
        padding: 14px 16px;
        border-radius: 12px;
        border: 1px solid #dee2e6;
        background: #f8f9fa;
        margin-bottom: 12px;
    }

    .form-check-input {
        transform: scale(1.3);
        margin-right: 10px;
    }

    .form-check-label {
        font-size: 1.1rem;
        margin-left: 8px;
    }

    input[type="file"] {
        font-size: 1.05rem;
        padding: 10px;
    }

    .attachment-info {
        font-size: 1rem;
        color: #495057;
    }

    .btn-submit {
        font-size: 1.3rem;
        padding: 14px;
        font-weight: 600;
    }

    hr {
        margin: 30px 0;
    }
</style>
</head>

<body>

<!-- Header -->
<%@ include file="AdminHeader.jsp" %>

<!-- Sidebar -->
<%@ include file="AdminSidebar.jsp" %>

<!-- 🔹 MAIN CONTENT -->
<div class="container my-5 pb-5">
    <div class="row justify-content-center">
        <div class="col-lg-8 col-md-10">

            <div class="card form-card p-5">

                <h3 class="text-center text-primary form-title mb-2">
                    📝 Report a Grievance
                </h3>

                <p class="text-center form-description mb-4">
                    Please fill this form carefully.  
                    Clear information helps us resolve your complaint faster.
                </p>

                <form action="./GrievanceCRUD"
                      method="post"
                      enctype="multipart/form-data"
                      onsubmit="return confirm('Are you sure you want to submit this grievance?');">
					
					<div class="mb-4">
					    <label for="exampleInputEmail1" class="form-label">👤 Id of User</label>
					    <input type="text" name="userId" class="form-control" required>
				   </div>
					
                    <!-- 🔹 DESCRIPTION -->
                    <div class="mb-4">
                        <label>🖊️ Grievance Description</label>
                        <textarea class="form-control"
                                  name="description"
                                  rows="5"
                                  placeholder="Example: Water leakage in hostel room 203 since last week..."
                                  required></textarea>
                        <small class="text-muted">
                            Write in simple words. Mention place and problem clearly.
                        </small>
                    </div>

                    <hr>

                    <!-- 🔹 CATEGORY -->
                    <div class="mb-4">
                        <label class="mb-3">📂 Select Category</label>

                        <div class="row">
                            <%
                                for (Category category : categories) {
                                    String id = "cat_" + category.getCategoryId();
                            %>
                            <div class="col-md-6">
                                <div class="form-check">
                                    <input class="form-check-input"
                                           type="radio"
                                           name="categoryId"
                                           id="<%=id%>"
                                           value="<%=category.getCategoryId()%>"
                                           required>
                                    <label class="form-check-label" for="<%=id%>">
                                        <%=category.getName()%>
                                    </label>
                                </div>
                            </div>
                            <%
                                }
                            %>
                        </div>
                    </div>

                    <hr>

                    <!-- 🔹 ATTACHMENTS -->
                    <div class="mb-4">
                        <label>📷 Upload Photos (Optional)</label>
                        <input type="file"
                               class="form-control"
                               name="photos"
                               multiple
                               accept="image/jpeg,image/png">

                        <div class="attachment-info mt-2" id="fileInfo">
                            You may upload photos if available. (JPG / PNG)
                        </div>
                    </div>

                    <hr>

                    <!-- 🔹 SUBMIT -->
                    <div class="d-grid">
                        <button type="submit" class="btn btn-success btn-submit">
                            ✅ Submit Grievance
                        </button>
                    </div>

                </form>

            </div>

        </div>
    </div>
</div>

<p> ${msg} </p>

<script>
    const fileInput = document.querySelector('input[type="file"]');
    const fileInfo = document.getElementById('fileInfo');

    fileInput.addEventListener('change', function () {
        if (this.files.length > 0) {
            fileInfo.innerText = this.files.length + " file(s) selected";
        } else {
            fileInfo.innerText = "You may upload photos if available.";
        }
    });
</script>

<footer>
    © 2025 Grievance Redressal Portal
</footer>
</body>
</html>