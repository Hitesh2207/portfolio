package com.hitech.portfolio.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hitech.portfolio.dao.HeroDao;
import com.hitech.portfolio.model.Hero;
import com.hitech.portfolio.repository.HeroRepository;
import com.hitech.portfolio.service.HeroService;

@Service
public class HeroServiceImpl extends AbstractServiceImpl implements HeroService {

	@Autowired
	HeroRepository heroRepository;

	private final HeroDao dao;

	public HeroServiceImpl(HeroDao dao) {
		this.dao = dao;
	}

	@Override
	public Hero getProfile(Long id) {

		Hero byId = dao.findById(id);
		return byId;

	}

}
