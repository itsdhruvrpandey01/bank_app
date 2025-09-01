package com.aurionpro.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.aurionpro.model.Account;
import com.aurionpro.model.User;
import com.aurionpro.service.AccountService;
import com.aurionpro.service.UserService;
import com.aurionpro.validators.PersonalDetailsValidator;

@WebServlet("/Signup")
public class SignupController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UserService userService = new UserService();
	AccountService accountService = new AccountService();

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String aadhar = request.getParameter("aadhar");
		String address = request.getParameter("address");
		String password = request.getParameter("password");
		String accountType = request.getParameter("accountType");
		String phone = request.getParameter("phone");
		RequestDispatcher requestDispatcher = null;
		StringBuffer errorMessage = new StringBuffer();
		if (!PersonalDetailsValidator.isStrongPassword(password)) {
			errorMessage.append(
					"Password Strength is weak must contain upper case, lower case,number,special character and must be 8 digit long.");
		}
		if (!PersonalDetailsValidator.isValidAadhar(aadhar)) {
			errorMessage.append("aadhar must be 12 digit long.");
		}
		if (!PersonalDetailsValidator.isValidEmail(email)) {
			errorMessage.append("Invalid email format. ");
		}
		if (!PersonalDetailsValidator.isValidPhone(phone)) {
			errorMessage.append("Mobile Number must be 10 digit long.");
		}
		if (!PersonalDetailsValidator.isValidAddress(address)) {
			errorMessage.append("Please enter address.");
		}
		if (!PersonalDetailsValidator.isValidName(name)) {
			errorMessage.append("Please enter your name.");
		}
		if (errorMessage.length() != 0) {
			requestDispatcher = request.getRequestDispatcher("SignUp.jsp");
			request.setAttribute("errors",  errorMessage.toString());
		} else {
			String customerId = userService.getNewCustomerId();
			User user = new User(0, name, customerId, email, false, aadhar, address, password, Long.parseLong(phone));
			boolean isadded = userService.insertUser(user);
			if (isadded) {
				Account account = new Account();
				account.setAccountType(accountType);
				account.setBalance(0);
				account.setIfcCode("BANK4140");
				account.setIsActive(false);
				account.setUserId(user.getId());
				boolean isAccountCreated = accountService.insettAccount(account);
				if (isAccountCreated) {
					requestDispatcher = request.getRequestDispatcher("Login.jsp");
				}
			} else {
				requestDispatcher = request.getRequestDispatcher("Error.jsp");
			}
		}
		requestDispatcher.forward(request, response);
	}
}