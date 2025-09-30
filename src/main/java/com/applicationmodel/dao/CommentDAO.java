package com.applicationmodel.dao;

import java.util.List;

import com.applicationmodel.dao.GenericDAO;
import com.applicationmodel.domain.Comment;





public interface CommentDAO extends GenericDAO<Comment, Integer> {
  
	List<Comment> findAll();
	






}


