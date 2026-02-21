package com.hitech.portfolio.dao.impl;

import java.util.List;

import com.hitech.portfolio.dao.AbstractDao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class AbstractDaoImpl<T> implements AbstractDao<T> {

	@PersistenceContext
	private EntityManager em;

	Class<T> table;

	public AbstractDaoImpl(Class<T> table) {
		this.table = table;
	}

	public Object getTable() {
		return this.table;
	}

	@Override
	public T findById(Long id) {

		TypedQuery<T> query = em.createQuery("SELECT h FROM Hero h WHERE h.id = " + id, table);
		return query.getSingleResult();

	}

	@Override
	public List<T> findAll() {

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<T> cq = cb.createQuery(table);
		Root<T> root = cq.from(table);
		cq.select(root);

		return em.createQuery(cq).getResultList();
	}

}
