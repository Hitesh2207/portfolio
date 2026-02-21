package com.hitech.portfolio.service.impl;

import org.springframework.stereotype.Service;

import com.hitech.portfolio.dao.AboutDao;
import com.hitech.portfolio.model.Hero;
import com.hitech.portfolio.service.AboutService;

@Service
public class AboutServiceImpl implements AboutService {

	AboutDao dao;

	public AboutServiceImpl(AboutDao dao) {
		this.dao = dao;
	}

	@Override
	public Hero getAbout(Long id) {

		Hero byId = dao.findById(id);

		return byId;
	}

}
