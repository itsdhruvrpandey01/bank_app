package com.aurionpro.service;

import java.util.List;

import com.aurionpro.dao.PassBookEntryDao;
import com.aurionpro.model.PassBookEntry;

public class PassBookEntryService {
	private PassBookEntryDao passbookDao = new PassBookEntryDao();

    public List<PassBookEntry> getPassbookEntries(int accountId) {
        return passbookDao.getPassbookEntries(accountId);
    }
}
