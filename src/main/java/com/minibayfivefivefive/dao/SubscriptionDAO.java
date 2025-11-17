package com.minibayfivefivefive.dao;

import java.util.List;
import java.util.Date;

import com.minibayfivefivefive.dao.GenericDAO;
import com.minibayfivefivefive.domain.Subscription;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface SubscriptionDAO extends GenericDAO<Subscription, Integer> {
  
	List<Subscription> findAll();
	


}

