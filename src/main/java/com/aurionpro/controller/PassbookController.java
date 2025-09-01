package com.aurionpro.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.aurionpro.model.PassBookEntry;
import com.aurionpro.model.Passbook;
import com.aurionpro.service.PassBookEntryService;
import com.aurionpro.service.PassbookService;

@WebServlet("/PassbookController")
public class PassbookController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	PassBookEntryService passbookService = new PassBookEntryService();
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
        Integer accountId = (Integer) session.getAttribute("accountId");

        if (accountId == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        List<PassBookEntry> passbookEntries = passbookService.getPassbookEntries(accountId);
        request.setAttribute("passbookEntries", passbookEntries);

        RequestDispatcher requestDispatcher = request.getRequestDispatcher("Passbook.jsp");
        requestDispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
