package com.aurionpro.controller;

import com.aurionpro.model.Account;
import com.aurionpro.model.User;
import com.aurionpro.service.AccountService;
import com.aurionpro.service.UserService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/AdminApprovalController")
public class AdminApprovalController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserService userService = new UserService();
    private AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Check session for admin
        HttpSession session = request.getSession();
        Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");

        if (isAdmin == null || !isAdmin) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Fetch all users
        List<User> allUsers = userService.getAllUsers();

        List<Map<String, Object>> pendingList = new ArrayList<>();
        List<Map<String, Object>> processedList = new ArrayList<>();

        for (User user : allUsers) {
            Account account = accountService.getAccountByUserId(user.getId());

            if (account != null) {
            	System.out.println(account.getAccountNumber());
                Map<String, Object> entry = new HashMap<>();
                entry.put("user", user);
                entry.put("account", account);

                if (account.getIsActive()) {
                    processedList.add(entry);
                } else {
                    // You can separate "rejected" and "pending" more strictly if needed
                    
                        pendingList.add(entry);
                }
            }
        }

        request.setAttribute("pendingList", pendingList);
        request.setAttribute("processedList", processedList);

        RequestDispatcher dispatcher = request.getRequestDispatcher("Admin.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int accountId = Integer.parseInt(request.getParameter("accountId"));
        String action = request.getParameter("action");

        boolean newStatus = action.equals("approve");

        accountService.updateAccountStatus(accountId, newStatus);

        // Redirect to refresh lists
        response.sendRedirect("AdminApprovalController");
    }
}
