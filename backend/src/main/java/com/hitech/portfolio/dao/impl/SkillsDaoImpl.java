package com.hitech.portfolio.dao.impl;

import org.springframework.stereotype.Repository;

import com.hitech.portfolio.dao.SkillsDao;
import com.hitech.portfolio.model.Skills;

@Repository
public class SkillsDaoImpl extends AbstractDaoImpl<Skills> implements SkillsDao {

	public SkillsDaoImpl() {
		super(Skills.class);
	}

}
