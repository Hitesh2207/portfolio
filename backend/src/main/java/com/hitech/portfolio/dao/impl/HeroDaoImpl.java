package com.hitech.portfolio.dao.impl;

import org.springframework.stereotype.Repository;

import com.hitech.portfolio.dao.HeroDao;
import com.hitech.portfolio.model.Hero;

@Repository
public class HeroDaoImpl extends AbstractDaoImpl<Hero> implements HeroDao {

	public HeroDaoImpl() {
		super(Hero.class);
	}

//	@PersistenceContext
//	private EntityManager em;
//
//	Hero heros = new Hero();

//	@Override
//	public Hero findById(Long id) {
//
//		TypedQuery<Hero> query = em.createQuery("SELECT h FROM Hero h WHERE h.id =" + id, Hero.class);
//		return query.setMaxResults(1).getSingleResult();
//
//	}

//	@Override
//	public List<Hero> findAll() {
//		CriteriaBuilder cb = em.getCriteriaBuilder();
//		CriteriaQuery<Hero> cq = cb.createQuery(Hero.class);
//		Root<Hero> root = cq.from(Hero.class);
//		cq.select(root);
//
//		return em.createQuery(cq).getResultList();
//	}

}
