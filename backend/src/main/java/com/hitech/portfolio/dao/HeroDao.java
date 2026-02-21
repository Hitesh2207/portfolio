package com.hitech.portfolio.dao;

import java.util.List;

import com.hitech.portfolio.model.Hero;

public interface HeroDao {

	public Hero findById(Long id);

	public List<Hero> findAll();

}
