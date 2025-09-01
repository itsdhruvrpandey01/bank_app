package com.aurionpro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.aurionpro.dbconfig.Connector;
import com.aurionpro.model.PassBookEntry;

public class PassBookEntryDao {
	private Connection connection = Connector.getConnection();
	public List<PassBookEntry> getPassbookEntries(int accountId) {
        List<PassBookEntry> entries = new ArrayList<>();

        String sql = "SELECT p.entry_time, p.balance_after_txn, t.transaction_type, t.amount, t.description " +
                     "FROM passbook p " +
                     "JOIN transactions t ON t.transaction_id = p.transaction_id " +
                     "WHERE p.account_id = ? " +
                     "ORDER BY p.entry_time DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                	PassBookEntry entry = new PassBookEntry();
                    entry.setEntryTime(rs.getTimestamp("entry_time"));
                    entry.setBalanceAfterTxn(rs.getDouble("balance_after_txn"));
                    entry.setTransactionType(rs.getString("transaction_type"));
                    entry.setAmount(rs.getDouble("amount"));
                    entry.setDescription(rs.getString("description"));
                    entries.add(entry);
                }
            }
        } catch (SQLException e) {
			e.printStackTrace();
		}
        return entries;
    }
}
