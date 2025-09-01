package com.aurionpro.service;

import java.util.List;

import com.aurionpro.dao.PassbookDao;
import com.aurionpro.model.Passbook;

public class PassbookService {
	private PassbookDao passbookDao = new PassbookDao();
	public List<Passbook> getPassbookEntriesByAccountId(int accountId){
		return passbookDao.getPassbookEntriesByAccountId(accountId);
	}
	public boolean insertPassbookEntry(Passbook passbook) {
		return passbookDao.insertPassbookEntry(passbook);
	}
}
