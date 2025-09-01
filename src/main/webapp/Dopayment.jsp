<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String userName = (String) session.getAttribute("username");
    if (userName == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Make Payment - Secure Bank</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f8;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .navbar-brand {
            font-weight: bold;
            font-size: 1.3rem;
        }

        .card {
            border-radius: 12px;
        }

        .card-header {
            font-size: 1.1rem;
            font-weight: 500;
        }

        .form-label {
            font-weight: 500;
        }

        .alert {
            border-radius: 8px;
        }

        .back-link {
            margin-top: 2rem;
        }

        .btn-success {
            background-color: #198754;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid px-4">
        <a class="navbar-brand" href="#">💳 Secure Payment</a>
        <div class="text-white ms-auto">
            Logged in as <strong><%= userName %></strong>
        </div>
    </div>
</nav>

<!-- Main Content -->
<div class="container mt-5">

    <!-- Alerts -->
    <c:if test="${not empty message}">
        <div class="alert alert-success text-center shadow-sm">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger text-center shadow-sm">${error}</div>
    </c:if>

<!-- Back to Dashboard -->
    <div class="back-link">
        <a href="DashBoard.jsp" class="btn btn-outline-secondary">⬅ Back to Dashboard</a>
    </div>
    <!-- Payment Card -->
    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white">
            📝 Enter Payment Details
        </div>
        <div class="card-body">
            <form action="DoPaymentController" method="post">

                <!-- Merchant Name -->
                <div class="mb-3">
                    <label for="merchant" class="form-label">Merchant Name</label>
                    <input type="text" class="form-control" id="merchant" name="merchant" placeholder="e.g. Amazon, Flipkart" required>
                </div>

                <!-- Amount -->
                <div class="mb-3">
                    <label for="amount" class="form-label">Amount (₹)</label>
                    <input type="number" class="form-control" id="amount" name="amount" step="0.01" min="1" required>
                </div>

                <!-- Payment Mode -->
                <div class="mb-3">
                    <label for="paymentMode" class="form-label">Payment Mode</label>
                    <select class="form-select" id="paymentMode" name="paymentMode" required>
                        <option value="">-- Select Payment Mode --</option>
                        <option value="UPI">UPI</option>
                        <option value="NEFT">NEFT</option>
                        <!-- Add more as needed -->
                    </select>
                </div>

                <!-- Submit Button -->
                <div class="d-grid">
                    <button type="submit" class="btn btn-success">Make Payment</button>
                </div>
            </form>
        </div>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
