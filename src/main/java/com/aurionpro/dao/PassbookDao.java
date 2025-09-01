package com.aurionpro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.aurionpro.dbconfig.Connector;
import com.aurionpro.model.Passbook;

public class PassbookDao {
	Connection connection = Connector.getConnection();
    public boolean insertPassbookEntry(Passbook passbook) {
        String sql = "INSERT INTO passbook (account_id, transaction_id, balance_after_txn) " +
                     "VALUES (?, ?, ?) RETURNING passbook_id";

        try (
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, passbook.getAccountId());
            stmt.setInt(2, passbook.getTransactionId());
            stmt.setDouble(3, passbook.getBalanceAfterTxn());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int generatedId = rs.getInt("passbook_id");
                passbook.setId(generatedId);
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public List<Passbook> getPassbookEntriesByAccountId(int accountId) {
        List<Passbook> passbookEntries = new ArrayList<>();
        String sql = "SELECT passbook_id, account_id, transaction_id, balance_after_txn, entry_time " +
                     "FROM passbook WHERE account_id = ? ORDER BY entry_time DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, accountId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Passbook entry = new Passbook();
                entry.setId(rs.getInt("passbook_id"));
                entry.setAccountId(rs.getInt("account_id"));
                entry.setTransactionId(rs.getInt("transaction_id"));
                entry.setBalanceAfterTxn(rs.getDouble("balance_after_txn"));
                entry.setEntryTime(rs.getDate("entry_time"));
                passbookEntries.add(entry);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return passbookEntries;
    }
}
