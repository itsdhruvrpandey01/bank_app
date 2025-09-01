<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page session="true" %>
<%
    String userName = (String) session.getAttribute("username");
    if (userName == null || session.getAttribute("isAdmin") == null || !(Boolean) session.getAttribute("isAdmin")) {
        response.sendRedirect("Login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Approval Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">🔐 Admin Dashboard</a>
        <span class="text-white">Welcome, <strong><%= userName %></strong></span>
    </div>
</nav>

<div class="container">

    <!-- Pending Accounts -->
    <h3 class="mb-3 text-primary">🕒 Pending Accounts</h3>
    <c:if test="${empty pendingList}">
        <p class="text-muted">No pending approvals.</p>
    </c:if>
    <c:if test="${not empty pendingList}">
        <table class="table table-bordered table-hover shadow-sm">
            <thead class="table-warning">
            <tr>
                <th>User ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Mobile</th>
                <th>Account Number</th>
                <th>IFSC</th>
                <th>Type</th>
                <th>Balance</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="entry" items="${pendingList}">
                <tr>
                    <td>${entry.user.id}</td>
                    <td>${entry.user.name}</td>
                    <td>${entry.user.email}</td>
                    <td>${entry.user.mobileNumber}</td>
                    <td>${entry.account.accountNumber}</td>
                    <td>${entry.account.ifcCode}</td>
                    <td>${entry.account.accountType}</td>
                    <td>₹${entry.account.balance}</td>
                    <td>
                        <form action="AdminApprovalController" method="post" class="d-flex gap-1">
                            <input type="hidden" name="accountId" value="${entry.account.id}">
                            <button class="btn btn-success btn-sm" name="action" value="approve">Approve</button>
                            <button class="btn btn-danger btn-sm" name="action" value="reject">Reject</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

    <!-- Approved/Rejected Accounts -->
    <h3 class="mt-5 mb-3 text-secondary">✅ Approved & ❌ Rejected Accounts</h3>
    <c:if test="${empty processedList}">
        <p class="text-muted">No processed accounts.</p>
    </c:if>
    <c:if test="${not empty processedList}">
        <table class="table table-bordered table-hover shadow-sm">
            <thead class="table-secondary">
            <tr>
                <th>User ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Account Number</th>
                <th>Type</th>
                <th>Status</th>
                <th>Change Status</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="entry" items="${processedList}">
                <tr>
                    <td>${entry.user.id}</td>
                    <td>${entry.user.name}</td>
                    <td>${entry.user.email}</td>
                    <td>${entry.account.accountNumber}</td>
                    <td>${entry.account.accountType}</td>
                    <td>
                        <span class="badge ${entry.account.isActive ? 'bg-success' : 'bg-danger'}">
                            ${entry.account.isActive ? 'Approved' : 'Rejected'}
                        </span>
                    </td>
                    <td>
                        <form action="AdminApprovalController" method="post">
                            <input type="hidden" name="accountId" value="${entry.account.id}">
                            <button class="btn btn-outline-${entry.account.isActive ? 'danger' : 'success'} btn-sm"
                                    name="action"
                                    value="${entry.account.isActive ? 'reject' : 'approve'}">
                                ${entry.account.isActive ? 'Reject Again' : 'Approve Again'}
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

    <!-- Back to Dashboard -->
    <div class="text-center mt-4">
        <a href="LogoutController" class="btn btn-dark">Logout</a>
    </div>
</div>

</body>
</html>
