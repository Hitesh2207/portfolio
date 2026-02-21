package com.hitech.portfolio.service;

import com.hitech.portfolio.model.Hero;

public interface HeroService extends AbstractService {

	public Hero getProfile(Long id);

}
