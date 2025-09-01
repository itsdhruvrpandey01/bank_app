package com.aurionpro.service;

import com.aurionpro.dao.AccountDao;
import com.aurionpro.model.Account;

public class AccountService {
	AccountDao accountDao = new AccountDao();
	public boolean insettAccount(Account account) {
		return accountDao.insertAccount(account);
	}
	public Integer getAccountId(int userId) {
		return accountDao.getAccountIdByUserId(userId);
	}
	public Account getAccountById(int id) {
		return accountDao.getAccountById(id);
	}
	public boolean updateBalance(int accountId, double newBalance) {
		return accountDao.updateBalance(accountId, newBalance);
	}
	public boolean updateAccountStatus(int accountId, boolean isActive) {
		return accountDao.updateAccountStatus(accountId, isActive);
	}
	public Account getAccountByUserId(int id) {
		return accountDao.getAccountByUserId(id);
	}
}
