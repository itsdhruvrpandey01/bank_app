package com.aurionpro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.aurionpro.dbconfig.Connector;
import com.aurionpro.model.Account;

public class AccountDao {
	private Connection connection = Connector.getConnection();
	public boolean insertAccount(Account account) {
        String sql = "INSERT INTO accounts (ifc_code, user_id, account_type, balance, isactive) " +
                     "VALUES (?, ?, ?, ?, ?) RETURNING account_number";

        try (Connection conn = Connector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, account.getIfcCode());
            stmt.setInt(2, account.getUserId());
            stmt.setString(3, account.getAccountType());
            stmt.setDouble(4, account.getBalance());
            stmt.setBoolean(5, account.getIsActive());

            // Execute and retrieve the generated account_number
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String generatedAccountNumber = rs.getString("account_number");
                account.setAccountNumber(generatedAccountNumber); // set it back to the object
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
	
	public Integer getAccountIdByUserId(int userId) {
	    String sql = "SELECT account_id FROM accounts WHERE user_id = ? AND isactive = true";

	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {

	        stmt.setInt(1, userId);
	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {
	            return rs.getInt("account_id");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null; 
	}
	
	public Account getAccountById(int id) {
		String sql = "SELECT * FROM accounts WHERE account_id = ?";
		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setInt(1, id);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				Account account = new Account();
				account.setId(rs.getInt("account_id"));
				account.setAccountNumber(rs.getString("account_number"));
				account.setIfcCode(rs.getString("ifc_code"));
				account.setUserId(rs.getInt("user_id"));
				account.setAccountType(rs.getString("account_type"));
				account.setBalance(rs.getDouble("balance"));
				account.setIsActive(rs.getBoolean("isactive"));
				return account;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	public Account getAccountByUserId(int id) {
		String sql = "SELECT * FROM accounts WHERE user_id = ?";
		try (PreparedStatement stmt = connection.prepareStatement(sql)) {
			stmt.setInt(1, id);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				Account account = new Account();
				account.setId(rs.getInt("account_id"));
				account.setAccountNumber(rs.getString("account_number"));
				account.setIfcCode(rs.getString("ifc_code"));
				account.setUserId(rs.getInt("user_id"));
				account.setAccountType(rs.getString("account_type"));
				account.setBalance(rs.getDouble("balance"));
				account.setIsActive(rs.getBoolean("isactive"));
				return account;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	public boolean updateBalance(int accountId, double newBalance) {
	    String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";

	    try (
	         PreparedStatement stmt = connection.prepareStatement(sql)) {

	        stmt.setDouble(1, newBalance);
	        stmt.setInt(2, accountId);

	        return stmt.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	public boolean updateAccountStatus(int accountId, boolean isActive) {
	    String sql = "UPDATE accounts SET isactive = ? WHERE account_id = ?";
	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        stmt.setBoolean(1, isActive);
	        stmt.setInt(2, accountId);
	        return stmt.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}

}
