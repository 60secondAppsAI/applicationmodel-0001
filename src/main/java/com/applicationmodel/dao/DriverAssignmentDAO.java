package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.DriverAssignment;





public interface DriverAssignmentDAO extends GenericDAO<DriverAssignment, Integer> {
  
	List<DriverAssignment> findAll();
	






}


