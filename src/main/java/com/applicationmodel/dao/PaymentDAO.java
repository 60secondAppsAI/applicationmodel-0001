package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


