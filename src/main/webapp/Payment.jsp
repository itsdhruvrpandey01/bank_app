<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String userName = (String) session.getAttribute("username");
    if (userName == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <title>Payment Details</title>
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link 
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" 
        rel="stylesheet" 
    />
    <style>
        body {
            background-color: #f8f9fa;
            min-height: 100vh;
        }
        nav.navbar {
            box-shadow: 0 2px 6px rgb(0 0 0 / 0.15);
        }
        .table thead th {
            vertical-align: middle;
        }
        .payment-amount {
            font-weight: 600;
            color: #198754; /* Bootstrap success color */
        }
        .payment-badge {
            font-size: 0.9rem;
            text-transform: uppercase;
            letter-spacing: 0.05em;
        }
        .container {
            max-width: 1100px;
        }
    </style>
</head>
<body>
<!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm mb-4">
        <div class="container-fluid px-4">
            <a class="navbar-brand fs-4" href="#">💳 Payment Details</a>
            <div class="ms-auto">
                <a href="DashBoard.jsp" class="btn btn-light btn-sm px-4">
                    ⬅ Back
                </a>
            </div>
        </div>
    </nav>
<div class="container mt-5">

    <div class="table-responsive shadow-sm rounded bg-white">
        <table class="table table-striped table-hover align-middle mb-0">
            <thead class="table-dark">
                <tr>
                    <th scope="col">Payment ID</th>
                    <th scope="col">Account ID</th>
                    <th scope="col">Transaction ID</th>
                    <th scope="col">Mode</th>
                    <th scope="col" class="text-end">Amount</th>
                    <th scope="col">Merchant</th>
                    <th scope="col">Time</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="pay" items="${payments}">
                    <tr>
                        <td>${pay.id}</td>
                        <td>${pay.accountId}</td>
                        <td>${pay.transactionId}</td>
                        <td>
                            <span class="badge bg-info text-dark payment-badge">
                                ${pay.paymentMode}
                            </span>
                        </td>
                        <td class="text-end payment-amount">
                            ₹${pay.amount}
                        </td>
                        <td>${pay.merchant}</td>
                        <td>${pay.paymentTime}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>

    <c:if test="${empty payments}">
        <div class="alert alert-warning text-center mt-4 shadow-sm">
            No payment records found for your account.
        </div>
    </c:if>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
