package com.hitech.portfolio.dao.impl;

import org.springframework.stereotype.Repository;

import com.hitech.portfolio.dao.AboutDao;
import com.hitech.portfolio.model.Hero;

@Repository
public class AboutDaoImpl extends AbstractDaoImpl<Hero> implements AboutDao {

	public AboutDaoImpl() {
		super(Hero.class);
	}

}
