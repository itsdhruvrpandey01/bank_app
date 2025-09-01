<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>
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
    <title>ATM Transaction - Secure Bank</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f4f6f8;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .card {
            border-radius: 12px;
            max-width: 480px;
            margin: 3rem auto;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }
        .btn-success {
            background-color: #198754;
            font-weight: 600;
        }
        .navbar-brand {
            font-weight: bold;
            font-size: 1.3rem;
        }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container px-4">
        <a class="navbar-brand" href="#">Secure Bank ATM</a>
        <div class="text-white ms-auto">
            Logged in as <strong><%= userName %></strong>
        </div>
    </div>
</nav>
<div class="text-center mb-5">
    <a href="DashBoard.jsp" class="btn btn-outline-secondary mt-3">⬅ Back to Dashboard</a>
</div>

<div class="card shadow">
    <div class="card-header bg-primary text-white text-center">
        <h4 class="mb-0">💳 ATM Transaction</h4>
    </div>
    <div class="card-body">
    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <div class="alert alert-danger text-center" role="alert">
            <%= error %>
        </div>
    <% } %>
        <form action="AtmController" method="post">

            <div class="mb-4">
                <label for="transactionType" class="form-label fw-semibold">Transaction Type</label>
                <select class="form-select" id="transactionType" name="transactionType" required>
                    <option value="" disabled selected>-- Select Transaction Type --</option>
                    <option value="credit">Credit (Deposit)</option>
                    <option value="debit">Debit (Withdraw)</option>
                </select>
            </div>

            <div class="mb-4">
                <label for="amount" class="form-label fw-semibold">Amount (₹)</label>
                <input type="number" class="form-control" id="amount" name="amount" min="1" step="0.01" placeholder="Enter amount" required>
            </div>

            <div class="mb-4">
                <label for="description" class="form-label fw-semibold">Description (optional)</label>
                <input type="text" class="form-control" id="description" name="description" maxlength="100" placeholder="e.g. ATM cash withdrawal">
            </div>

            <button type="submit" class="btn btn-success w-100">Submit Transaction</button>
        </form>
    </div>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
