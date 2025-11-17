package com.minibayfivefivefive.dao;

import java.util.List;
import java.util.Date;

import com.minibayfivefivefive.dao.GenericDAO;
import com.minibayfivefivefive.domain.Report;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ReportDAO extends GenericDAO<Report, Integer> {
  
	List<Report> findAll();
	


}

