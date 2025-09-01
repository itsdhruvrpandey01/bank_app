package com.aurionpro.service;

import java.util.List;

import com.aurionpro.dao.UserDao;
import com.aurionpro.model.User;

public class UserService {
	UserDao userDao = new UserDao();
	public boolean insertUser(User user) {
		return userDao.insertUser(user);
	}
	public boolean checkCredentials(String email, String passwordHash) {
		return userDao.checkCredentials(email, passwordHash);
	}
	public User getUserByEmail(String email) {
		return userDao.getUserByEmail(email);
	}
	public List<User> getAllUsers(){
		return userDao.getAllUsers();
	}
	public String getNewCustomerId() {
		return userDao.generateNextCustomerId();
	}
}
