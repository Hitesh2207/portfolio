package com.hitech.portfolio.dao;

import java.util.List;

public interface AbstractDao<T> {

	public T findById(Long id);

	public List<T> findAll();

}
