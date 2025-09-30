package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.Bus;





public interface BusDAO extends GenericDAO<Bus, Integer> {
  
	List<Bus> findAll();
	






}


