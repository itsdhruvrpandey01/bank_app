package com.aurionpro.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.aurionpro.model.User;
import com.aurionpro.service.AccountService;
import com.aurionpro.service.UserService;


@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	
	UserService userService = new UserService();
	AccountService accountService = new AccountService();
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	        String email = request.getParameter("email");
	        String password = request.getParameter("password");
	        System.out.println(email);
	        System.out.println(password);
	        boolean isValid = userService.checkCredentials(email, password);
	        System.out.println(isValid);
	        RequestDispatcher requestDispatcher = null;
	        if (isValid) {
	            User user = userService.getUserByEmail(email);

	            HttpSession session = request.getSession();
	            session.setAttribute("loggedInUser", user);
	            session.setAttribute("username", user.getName());
	            if (user.isAdmin()) {
	            	session.setAttribute("isAdmin", true);
	            	response.sendRedirect("AdminApprovalController");
	            	return;
	            } else {
	            	System.out.println("YES");
	            	int accountId = accountService.getAccountId(user.getId());
		            session.setAttribute("accountId",accountId);
	            	requestDispatcher = request.getRequestDispatcher("DashBoard.jsp");
	            }

	        } else {
	            request.setAttribute("error", "Invalid email or password.");
	            requestDispatcher = request.getRequestDispatcher("Login.jsp");
	        }
	        requestDispatcher.forward(request, response);
	    }
}
