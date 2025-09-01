<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Create Bank Account</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

<style>
body {
	background-color: #f1f3f6;
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

.signup-card {
	max-width: 600px;
	margin: 4% auto;
	padding: 2rem 2.5rem;
	background-color: #ffffff;
	border-radius: 12px;
	box-shadow: 0px 8px 25px rgba(0, 0, 0, 0.08);
}

.signup-title {
	text-align: center;
	color: #003366;
	margin-bottom: 1.8rem;
	font-size: 1.9rem;
	font-weight: 600;
}

.form-label {
	font-weight: 500;
}

.btn-primary {
	background-color: #003366;
	border: none;
}

.btn-primary:hover {
	background-color: #002244;
}

.bank-logo {
	display: block;
	margin: 0 auto 1.5rem;
	width: 90px;
}

@media ( max-width : 576px) {
	.signup-card {
		padding: 1.5rem;
	}
}
</style>
</head>
<body>

	<div class="container">
		<div class="signup-card">
			<!-- Optional Bank Logo -->
			<img src="https://img.icons8.com/ios-filled/100/003366/bank.png"
				class="bank-logo" alt="Bank Logo" />

			<h2 class="signup-title">Create Your Bank Account</h2>

			<c:if test="${not empty errors}">
				<div class="alert alert-danger">
					<ul class="mb-0">
						<c:forEach var="err" items="${fn:split(errors, '.')}">
							<c:if test="${not empty err}">
								<li>${err}</li>
							</c:if>
						</c:forEach>
					</ul>
				</div>
			</c:if>

			<form action="Signup" method="post">

				<!-- Full Name -->
				<div class="mb-3">
					<label for="name" class="form-label">Full Name</label> <input
						type="text" class="form-control" id="name" name="name"
						placeholder="John Doe" required>
				</div>

				<!-- Email -->
				<div class="mb-3">
					<label for="email" class="form-label">Email Address</label> <input
						type="email" class="form-control" id="email" name="email"
						placeholder="example@bank.com" required>
				</div>

				<!-- Phone -->
				<div class="mb-3">
					<label for="phone" class="form-label">Mobile Number</label> <input
						type="text" class="form-control" id="phone" name="phone"
						maxlength="10" pattern="\d{10}" placeholder="10-digit number"
						required>
				</div>

				<!-- Aadhar -->
				<div class="mb-3">
					<label for="aadhar" class="form-label">Aadhar Number</label> <input
						type="text" class="form-control" id="aadhar" name="aadhar"
						maxlength="12" pattern="\d{12}" placeholder="12-digit number"
						required>
				</div>

				<!-- Address -->
				<div class="mb-3">
					<label for="address" class="form-label">Residential Address</label>
					<textarea class="form-control" id="address" name="address" rows="3"
						required></textarea>
				</div>

				<!-- Password -->
				<div class="mb-3">
					<label for="password" class="form-label">Create Password</label> <input
						type="password" class="form-control" id="password" name="password"
						placeholder="Choose a secure password" required>
				</div>

				<!-- Account Type -->
				<div class="mb-3">
					<label for="accountType" class="form-label">Account Type</label> <select
						class="form-select" id="accountType" name="accountType" required>
						<option value="" selected disabled>Select Account Type</option>
						<option value="savings">Savings Account</option>
						<option value="current">Current Account</option>
					</select>
				</div>

				<!-- Submit -->
				<button type="submit" class="btn btn-primary w-100">Create
					Account</button>
			</form>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
