package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.ApprovedBy;





public interface ApprovedByDAO extends GenericDAO<ApprovedBy, Integer> {
  
	List<ApprovedBy> findAll();
	






}


