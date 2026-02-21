package com.hitech.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.hitech.portfolio.model.Hero;

@Repository
public interface AbstractRepository extends JpaRepository<Hero, Long>, JpaSpecificationExecutor<Hero> {

}
