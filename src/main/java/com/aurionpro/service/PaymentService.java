package com.aurionpro.service;

import java.util.List;

import com.aurionpro.dao.PaymentDao;
import com.aurionpro.model.Payment;

public class PaymentService {
	PaymentDao paymentDao = new PaymentDao();
	public List<Payment> getPaymentsByAccountId(int accountId){
		return paymentDao.getPaymentsByAccountId(accountId);
	}
	public boolean insertPayment(Payment payment) {
		return paymentDao.insertPayment(payment);
	}
}
