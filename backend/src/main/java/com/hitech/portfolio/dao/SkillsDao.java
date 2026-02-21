package com.hitech.portfolio.dao;

import java.util.List;

import com.hitech.portfolio.model.Skills;

public interface SkillsDao {

	public Skills findById(Long id);

	public List<Skills> findAll();

}
