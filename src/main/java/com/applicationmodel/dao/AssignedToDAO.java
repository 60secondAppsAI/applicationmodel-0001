package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.AssignedTo;





public interface AssignedToDAO extends GenericDAO<AssignedTo, Integer> {
  
	List<AssignedTo> findAll();
	






}


