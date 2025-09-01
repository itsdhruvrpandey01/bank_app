<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Secure Bank Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f1f3f6;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .login-card {
            max-width: 420px;
            margin: 6% auto;
            padding: 2.5rem 2rem;
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0px 8px 30px rgba(0, 0, 0, 0.07);
        }

        .login-logo {
            display: block;
            margin: 0 auto 1.5rem;
            width: 100px;
        }

        .login-title {
            text-align: center;
            color: #003366;
            margin-bottom: 1rem;
            font-size: 1.8rem;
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

        .signup-link {
            text-align: center;
            margin-top: 1.2rem;
            font-size: 0.95rem;
        }

        .signup-link a {
            color: #003366;
            text-decoration: none;
            font-weight: 500;
        }

        .signup-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="login-card">
        <!-- Replace with your logo -->
        <img src="https://img.icons8.com/ios-filled/100/003366/bank.png" alt="Bank Logo" class="login-logo">

        <h2 class="login-title">Welcome to Secure Bank</h2>

        <form method="post" action="LoginController">
            <div class="mb-3">
                <label for="email" class="form-label">Email Address</label>
                <input 
                    type="email" 
                    class="form-control" 
                    id="email" 
                    name="email" 
                    placeholder="e.g. user@securebank.com" 
                    required>
            </div>

            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input 
                    type="password" 
                    class="form-control" 
                    id="password" 
                    name="password" 
                    placeholder="Enter your password" 
                    required>
            </div>

            <button type="submit" class="btn btn-primary w-100 mt-2">Login</button>

            <div class="signup-link">
                Don’t have an account? <a href="SignUp.jsp">Create one</a>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
