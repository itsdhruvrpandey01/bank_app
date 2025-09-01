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
import com.aurionpro.model.Passbook;
import com.aurionpro.model.Transaction;
import com.aurionpro.service.AccountService;
import com.aurionpro.service.PassbookService;
import com.aurionpro.service.TransactionService;


@WebServlet("/AtmController")
public class AtmController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AtmController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
        Integer accountId = (Integer) session.getAttribute("accountId");

        if (accountId == null) {
            response.sendRedirect("Login.jsp");
            return;
        }
        RequestDispatcher requestDispatcher = request.getRequestDispatcher("Atm.jsp");
        requestDispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	 private TransactionService transactionService = new TransactionService();
	    private PassbookService passbookService = new PassbookService();
	    private AccountService accountService = new AccountService();

	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        HttpSession session = request.getSession();
	        Integer accountId = (Integer)session.getAttribute("accountId");
	        Account account = accountService.getAccountById(accountId);

	        if (account == null) {
	            response.sendRedirect("Login.jsp");
	            return;
	        }

	        String transactionType = request.getParameter("transactionType");
	        double amount = Double.parseDouble(request.getParameter("amount"));
	        String description = request.getParameter("description");

	        double currentBalance = account.getBalance();
	        double updatedBalance = currentBalance;

	        if (transactionType.equalsIgnoreCase("debit")) {
	            if (amount > currentBalance) {
	                request.setAttribute("error", "Insufficient Balance");
	                request.getRequestDispatcher("Atm.jsp").forward(request, response);
	                return;
	            }
	            updatedBalance = currentBalance - amount;
	        } else if (transactionType.equalsIgnoreCase("credit")) {
	            updatedBalance = currentBalance + amount;
	        }

	        // 1. Create Transaction
	        Transaction transaction = new Transaction();
	        transaction.setAccountId(accountId);
	        transaction.setTransactionType(transactionType);
	        transaction.setAmount(amount);
	        transaction.setDescription(description);

	        transactionService.insertTransaction(transaction);

	        // 2. Update Account Balance
	        account.setBalance(updatedBalance);
	        accountService.updateBalance(accountId, updatedBalance);

	        // 3. Add Passbook Entry
	        Passbook passbook = new Passbook();
	        passbook.setAccountId(accountId);
	        passbook.setTransactionId(transaction.getId());
	        passbook.setBalanceAfterTxn(updatedBalance);
	        passbookService.insertPassbookEntry(passbook);

	        // 4. Redirect or show success
	        request.setAttribute("message", "Transaction Successful!");
	        request.getRequestDispatcher("Atm.jsp").forward(request, response);
	    }

}
