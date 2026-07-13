package com.aladdinworks.dao;

import java.util.List;
import java.util.Date;

import com.aladdinworks.dao.GenericDAO;
import com.aladdinworks.domain.DataCenter;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface DataCenterDAO extends GenericDAO<DataCenter, Integer> {
  
	List<DataCenter> findAll();
	


}

