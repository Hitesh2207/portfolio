package com.hitech.portfolio.service.impl;

import org.springframework.beans.factory.annotation.Autowired;

import com.hitech.portfolio.dao.SkillsDao;
import com.hitech.portfolio.model.Skills;
import com.hitech.portfolio.service.SkillsService;

public class SkillsServiceImpl extends AbstractServiceImpl implements SkillsService {

	@Autowired
	SkillsDao dao;

	public SkillsServiceImpl(SkillsDao dao) {
		this.dao = dao;
	}

	@Override
	public Skills getSkills(Long id) {
		Skills byId = dao.findById(id);
		return byId;
	}

}
