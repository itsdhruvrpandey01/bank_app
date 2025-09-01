package com.aurionpro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.aurionpro.dbconfig.Connector;
import com.aurionpro.model.User;

public class UserDao {
	private Connection connection = Connector.getConnection();
    
    public boolean checkCredentials(String email, String passwordHash) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ? AND password_hash = ?";
        
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, passwordHash);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace(); 
        }
        return false;
    }

    public User getUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, email);
            
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("user_id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setCustomerId(rs.getString("customer_id"));
                    user.setAadharNo(rs.getString("aadhar_no"));
                    user.setAddress(rs.getString("address"));
                    user.setAdmin(rs.getBoolean("is_admin"));
                    user.setMobileNumber(rs.getLong("mobile_number"));
                    return user;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean insertUser(User user) {
        String sql = "INSERT INTO users ( name, customer_id, email, is_admin, aadhar_no, address, password_hash, mobile_number) " +
                     "VALUES ( ?, ?, ?, ?, ?, ?, ?, ?) RETURNING user_id";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getCustomerId());
            preparedStatement.setString(3, user.getEmail());
            preparedStatement.setBoolean(4, user.isAdmin());
            preparedStatement.setString(5, user.getAadharNo());
            preparedStatement.setString(6, user.getAddress());
            preparedStatement.setString(7, user.getPasswordHash());
            preparedStatement.setLong(8, user.getMobileNumber());

            ResultSet rs = preparedStatement.executeQuery();
            if(rs.next()) {
            	int userId = rs.getInt("user_id");
            	user.setId(userId);
            	return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    public List<User> getAllUsers() {
        List<User> pendingUsers = new ArrayList<>();
        String sql = "SELECT DISTINCT u.* " +
                     "FROM users u " +
                     "JOIN accounts a ON u.user_id = a.user_id ";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setCustomerId(rs.getString("customer_id"));
                user.setEmail(rs.getString("email"));
                user.setAadharNo(rs.getString("aadhar_no"));
                user.setAddress(rs.getString("address"));
                user.setPasswordHash(rs.getString("password_hash"));
                user.setMobileNumber(rs.getLong("mobile_number"));
                user.setAdmin(rs.getBoolean("is_admin"));
                pendingUsers.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pendingUsers;
    }
    
    public String generateNextCustomerId() {
        String prefix = "BANK";
        String sql = "SELECT customer_id FROM users ORDER BY user_id DESC LIMIT 1";

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                String lastId = resultSet.getString("customer_id");
                String numericPart = lastId.replaceAll("\\D", ""); 
                int number = Integer.parseInt(numericPart);
                int nextNumber = number + 1;
                return prefix + String.format("%04d", nextNumber);
            } else {
                return prefix + "0001";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
