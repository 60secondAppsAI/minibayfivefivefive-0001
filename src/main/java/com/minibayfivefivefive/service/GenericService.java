package com.minibayfivefivefive.service;

import com.minibayfivefivefive.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}