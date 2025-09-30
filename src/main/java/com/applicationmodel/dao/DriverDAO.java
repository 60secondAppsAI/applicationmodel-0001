package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.Driver;





public interface DriverDAO extends GenericDAO<Driver, Integer> {
  
	List<Driver> findAll();
	






}


