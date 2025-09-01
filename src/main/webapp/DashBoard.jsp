<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true"%>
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
    <title>User Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f8;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .navbar-brand {
            font-weight: bold;
            font-size: 1.5rem;
        }

        .dashboard-header {
            padding: 2rem 0 1rem 0;
            text-align: center;
            color: #003366;
        }

        .card {
            border: none;
            border-radius: 10px;
            transition: all 0.3s ease;
        }

        .card:hover {
            transform: translateY(-4px);
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
        }

        .card-title {
            font-size: 1.2rem;
            font-weight: 600;
            color: #003366;
        }

        .card-text {
            font-size: 0.95rem;
            color: #555;
        }

        .btn {
            border-radius: 6px;
        }

        .logout-btn {
            color: white;
            text-decoration: none;
            margin-left: 15px;
        }

        .logout-btn:hover {
            text-decoration: underline;
        }

        .footer {
            margin-top: 3rem;
            text-align: center;
            color: #888;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid px-4">
        <a class="navbar-brand" href="#">Secure Bank</a>
        <div class="ms-auto text-white d-flex align-items-center">
            Welcome, <strong class="ms-2 me-3"><%= userName %></strong>
            <a href="LogoutController" class="logout-btn">Logout</a>
        </div>
    </div>
</nav>

<!-- Dashboard Header -->
<div class="container dashboard-header">
    <h2>Your Dashboard</h2>
    <p class="text-muted">Manage your account, payments, transactions, and more.</p>
</div>

<!-- Dashboard Cards -->
<div class="container">
    <div class="row g-4">

        <!-- View Passbook -->
        <div class="col-md-6 col-lg-3">
            <div class="card h-100 shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Passbook</h5>
                    <p class="card-text">Check your account balance and transaction history.</p>
                    <a href="PassbookController" class="btn btn-primary w-100">View</a>
                </div>
            </div>
        </div>

        <!-- Payment -->
        <div class="col-md-6 col-lg-3">
            <div class="card h-100 shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Payments</h5>
                    <p class="card-text">Make new payments or view payment records.</p>
                    <div class="d-grid gap-2">
                        <a href="PaymentController" class="btn btn-outline-primary">View</a>
                        <a href="DoPaymentController" class="btn btn-success">Perform</a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Transactions -->
        <div class="col-md-6 col-lg-3">
            <div class="card h-100 shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Transactions</h5>
                    <p class="card-text">Review and perform transaction activities.</p>
                    <div class="d-grid gap-2">
                        <a href="TransactionController" class="btn btn-outline-info">View</a>
                        <a href="AtmController" class="btn btn-warning text-white">Perform</a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Profile -->
        <div class="col-md-6 col-lg-3">
            <div class="card h-100 shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Your Profile</h5>
                    <p class="card-text">View or update your personal account information.</p>
                    <a href="ProfileController" class="btn btn-secondary w-100">Manage</a>
                </div>
            </div>
        </div>

    </div>
</div>

<!-- Footer -->
<div class="footer mt-5">
    &copy; 2025 Secure Bank. All rights reserved.
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
