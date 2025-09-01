package com.aurionpro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.aurionpro.dbconfig.Connector;
import com.aurionpro.model.Transaction;

public class TransactionDao {
	Connection connection = Connector.getConnection();

    public boolean insertTransaction(Transaction transaction) {
        String sql = "INSERT INTO transactions (account_id, transaction_type, amount, description) " +
                     "VALUES (?, ?, ?, ?) RETURNING transaction_id";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, transaction.getAccountId());
            stmt.setString(2, transaction.getTransactionType());
            stmt.setDouble(3, transaction.getAmount());
            stmt.setString(4, transaction.getDescription());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int generatedId = rs.getInt("transaction_id");
                transaction.setId(generatedId);
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public List<Transaction> getTransactionsByAccountId(int accountId) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT transaction_id, account_id, transaction_type, amount, description, transaction_date " +
                     "FROM transactions WHERE account_id = ? ORDER BY transaction_date DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, accountId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Transaction txn = new Transaction();
                txn.setId(rs.getInt("transaction_id"));
                txn.setAccountId(rs.getInt("account_id"));
                txn.setTransactionType(rs.getString("transaction_type"));
                txn.setAmount(rs.getDouble("amount"));
                txn.setDescription(rs.getString("description"));
                txn.setTransactionDate(rs.getTimestamp("transaction_date"));
                transactions.add(txn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}
