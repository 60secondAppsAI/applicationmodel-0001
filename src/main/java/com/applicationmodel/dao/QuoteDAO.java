package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.Quote;





public interface QuoteDAO extends GenericDAO<Quote, Integer> {
  
	List<Quote> findAll();
	






}


