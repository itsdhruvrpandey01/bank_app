package com.aurionpro.service;

import java.util.List;

import com.aurionpro.dao.TransactionDao;
import com.aurionpro.model.Transaction;

public class TransactionService {
	TransactionDao transactionDao = new TransactionDao();
	public List<Transaction> getTransactionsByAccountId(int accountId) {
		return transactionDao.getTransactionsByAccountId(accountId);
	}
	public boolean insertTransaction(Transaction transaction) {
		return transactionDao.insertTransaction(transaction);
	}
}
