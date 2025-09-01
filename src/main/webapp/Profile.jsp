<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Profile - Secure Bank</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f8;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .profile-title {
            color: #003366;
            font-weight: 600;
        }

        .card {
            border: none;
            border-radius: 12px;
        }

        .card-header {
            font-weight: 500;
            font-size: 1.1rem;
        }

        .info-label {
            font-weight: 500;
            color: #555;
        }

        .info-value {
            color: #222;
        }

        .back-btn {
            text-decoration: none;
            font-size: 0.9rem;
        }

        .badge {
            font-size: 0.8rem;
        }
    </style>
</head>
<body>

<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="profile-title">👤 User Profile</h2>
        <a href="DashBoard.jsp" class="btn btn-outline-secondary">⬅ Back to Dashboard</a>
    </div>

    <!-- User Info -->
    <div class="card shadow-sm mb-4">
        <div class="card-header bg-primary text-white">Personal Information</div>
        <div class="card-body">
            <div class="row mb-2">
                <div class="col-md-6"><span class="info-label">Name:</span> <span class="info-value">${user.name}</span></div>
                <div class="col-md-6"><span class="info-label">Email:</span> <span class="info-value">${user.email}</span></div>
            </div>
            <div class="row mb-2">
                <div class="col-md-6"><span class="info-label">Customer ID:</span> <span class="info-value">${user.customerId}</span></div>
                <div class="col-md-6"><span class="info-label">Mobile:</span> <span class="info-value">${user.mobileNumber}</span></div>
            </div>
            <div class="row mb-2">
                <div class="col-md-6"><span class="info-label">Aadhar No:</span> <span class="info-value">${user.aadharNo}</span></div>
                <div class="col-md-6">
                    <span class="info-label">Role:</span>
                    <span class="badge bg-${user.admin ? 'danger' : 'success'}">
                        ${user.admin ? 'Admin' : 'Customer'}
                    </span>
                </div>
            </div>
            <div class="row">
                <div class="col-12"><span class="info-label">Address:</span> <span class="info-value">${user.address}</span></div>
            </div>
        </div>
    </div>

    <!-- Account Info -->
    <div class="card shadow-sm">
        <div class="card-header bg-success text-white">Account Details</div>
        <div class="card-body">
            <div class="row mb-2">
                <div class="col-md-6"><span class="info-label">Account No:</span> <span class="info-value">${account.accountNumber}</span></div>
                <div class="col-md-6"><span class="info-label">Type:</span> <span class="info-value">${account.accountType}</span></div>
            </div>
            <div class="row mb-2">
                <div class="col-md-6"><span class="info-label">IFC Code:</span> <span class="info-value">${account.ifcCode}</span></div>
                <div class="col-md-6"><span class="info-label">Balance:</span> <span class="info-value">₹${account.balance}</span></div>
            </div>
            <div class="row">
                <div class="col-md-6">
                    <span class="info-label">Status:</span>
                    <span class="badge bg-${account.isActive ? 'success' : 'secondary'}">
                        ${account.isActive ? 'Active' : 'Inactive'}
                    </span>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
