package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.BusAssignment;





public interface BusAssignmentDAO extends GenericDAO<BusAssignment, Integer> {
  
	List<BusAssignment> findAll();
	






}


