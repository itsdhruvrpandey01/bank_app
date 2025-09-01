package com.aurionpro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.aurionpro.dbconfig.Connector;
import com.aurionpro.model.Payment;

public class PaymentDao {
	Connection connection = Connector.getConnection();

    public boolean insertPayment(Payment payment) {
        String sql = "INSERT INTO payments (account_id, transaction_id, payment_mode, amount, merchant) " +
                     "VALUES (?, ?, ?, ?, ?) RETURNING payment_id";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, payment.getAccountId());
            stmt.setInt(2, payment.getTransactionId());
            stmt.setString(3, payment.getPaymentMode());
            stmt.setDouble(4, payment.getAmount());
            stmt.setString(5, payment.getMerchant());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int generatedId = rs.getInt("payment_id");
                payment.setId(generatedId);
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public List<Payment> getPaymentsByAccountId(int accountId) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT payment_id, account_id, transaction_id, payment_mode, amount, merchant, payment_time " +
                     "FROM payments WHERE account_id = ? ORDER BY payment_time DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, accountId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Payment payment = new Payment();
                payment.setId(rs.getInt("payment_id"));
                payment.setAccountId(rs.getInt("account_id"));
                payment.setTransactionId(rs.getInt("transaction_id"));
                payment.setPaymentMode(rs.getString("payment_mode"));
                payment.setAmount(rs.getDouble("amount"));
                payment.setMerchant(rs.getString("merchant"));
                payment.setPaymentTime(rs.getTimestamp("payment_time"));
                payments.add(payment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payments;
    }
}
