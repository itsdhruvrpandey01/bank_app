package com.aurionpro.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.aurionpro.model.Account;
import com.aurionpro.model.User;
import com.aurionpro.service.AccountService;

@WebServlet("/ProfileController")
public class ProfileController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	AccountService accountService = new AccountService();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Get email from session
				HttpSession session = request.getSession(false);
				User user = (User) session.getAttribute("loggedInUser");

				if (user == null) {
					response.sendRedirect("Login.jsp");
					return;
				}

				Integer accountId = (Integer)session.getAttribute("accountId");
				if (accountId == null) {
					request.setAttribute("error", "Account not found for the user.");
					request.getRequestDispatcher("error.jsp").forward(request, response);
					return;
				}

				Account account = accountService.getAccountById(accountId);  

				request.setAttribute("user", user);
				request.setAttribute("account", account);

				RequestDispatcher requestDispatcher = request.getRequestDispatcher("Profile.jsp");
				requestDispatcher.forward(request, response);
			}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
