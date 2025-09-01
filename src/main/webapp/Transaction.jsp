<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Transaction History - Secure Bank</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f8;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }


        .badge {
            font-size: 0.75rem;
        }
        
         .card {
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
        }

        .no-data {
            background-color: #fff;
            border: 1px dashed #ccc;
            padding: 2rem;
            border-radius: 12px;
            text-align: center;
            margin-top: 2rem;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container px-4">
        <a class="navbar-brand fw-bold" href="#">💰 Transaction History</a>
        <a href="DashBoard.jsp" class="btn btn-light me-3">⬅ Back</a>
    </div>
</nav>

<div class="container">
    <div class="card">

        <!-- Table Content -->
        <div class="bg-white shadow-sm rounded">
            <table class="table table-bordered table-hover text-center align-middle">
                <thead class="table-dark">
                    <tr>
                        <th>Transaction ID</th>
                        <th>Account ID</th>
                        <th>Type</th>
                        <th>Amount</th>
                        <th>Description</th>
                        <th>Date</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="txn" items="${transactions}">
                        <tr class="${txn.transactionType == 'credit' ? 'table-success' : 'table-danger'}">
                            <td>${txn.id}</td>
                            <td>${txn.accountId}</td>
                            <td>
                                <span class="badge ${txn.transactionType == 'credit' ? 'bg-success' : 'bg-danger'} text-uppercase">
                                    ${txn.transactionType}
                                </span>
                            </td>
                            <td><strong>₹${txn.amount}</strong></td>
                            <td>${txn.description}</td>
                            <td>${txn.transactionDate}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- No Data Message -->
        <c:if test="${empty transactions}">
            <div class="no-data">
                <h5 class="text-muted">No transactions found.</h5>
                <p class="text-secondary">Once you start making transactions, they will appear here.</p>
            </div>
        </c:if>

    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
