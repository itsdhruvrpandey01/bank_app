package com.aurionpro.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.aurionpro.model.Account;
import com.aurionpro.model.Passbook;
import com.aurionpro.model.Payment;
import com.aurionpro.model.Transaction;
import com.aurionpro.service.AccountService;
import com.aurionpro.service.PassbookService;
import com.aurionpro.service.PaymentService;
import com.aurionpro.service.TransactionService;

@WebServlet("/DoPaymentController")
public class DoPaymentController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private PaymentService paymentService = new PaymentService();
    private TransactionService transactionService = new TransactionService();
    private AccountService accountService = new AccountService();
    private PassbookService passbookService = new PassbookService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer accountId = (Integer) session.getAttribute("accountId");

        if (accountId == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("Dopayment.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer accountId = (Integer) session.getAttribute("accountId");

        if (accountId == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        Account account = accountService.getAccountById(accountId);
        if (account == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Get form input
        String paymentMode = request.getParameter("paymentMode");
        String merchant = request.getParameter("merchant");
        double amount = Double.parseDouble(request.getParameter("amount"));
        double currentBalance = account.getBalance();

        if (amount > currentBalance) {
            request.setAttribute("error", "Insufficient balance for payment.");
            request.getRequestDispatcher("Dopayment.jsp").forward(request, response);
            return;
        }

        // 1. Insert transaction
        Transaction txn = new Transaction();
        txn.setAccountId(accountId);
        txn.setTransactionType("debit");
        txn.setAmount(amount);
        txn.setDescription("Payment to " + merchant);

        boolean txnInserted = transactionService.insertTransaction(txn);
        if (!txnInserted) {
            request.setAttribute("error", "Transaction failed.");
            request.getRequestDispatcher("Dopayment.jsp").forward(request, response);
            return;
        }

        // 2. Insert payment
        Payment payment = new Payment();
        payment.setAccountId(accountId);
        payment.setTransactionId(txn.getId());
        payment.setPaymentMode(paymentMode);
        payment.setAmount(amount);
        payment.setMerchant(merchant);

        boolean paymentInserted = paymentService.insertPayment(payment);
        if (!paymentInserted) {
            request.setAttribute("error", "Payment entry failed.");
            request.getRequestDispatcher("Dopayment.jsp").forward(request, response);
            return;
        }

        // 3. Update balance
        double updatedBalance = currentBalance - amount;
        account.setBalance(updatedBalance);
        accountService.updateBalance(accountId, updatedBalance);

        // 4. Insert passbook
        Passbook passbook = new Passbook();
        passbook.setAccountId(accountId);
        passbook.setTransactionId(txn.getId());
        passbook.setBalanceAfterTxn(updatedBalance);
        passbookService.insertPassbookEntry(passbook);

        // 5. Success
        request.setAttribute("message", "✅ Payment Successful!");
        request.getRequestDispatcher("Dopayment.jsp").forward(request, response);
    }
}
