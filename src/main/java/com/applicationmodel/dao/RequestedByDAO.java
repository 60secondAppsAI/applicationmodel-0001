package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.RequestedBy;





public interface RequestedByDAO extends GenericDAO<RequestedBy, Integer> {
  
	List<RequestedBy> findAll();
	






}


