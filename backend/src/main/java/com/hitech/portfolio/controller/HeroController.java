package com.hitech.portfolio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hitech.portfolio.model.Hero;
import com.hitech.portfolio.service.HeroService;

@RestController
@RequestMapping("/apiHero")
@CrossOrigin("http://localhost:5173")
public class HeroController extends AbstractController {

	@Autowired
	HeroService heroService;

	@GetMapping("/getProfile/{id}")
	public ResponseEntity<Hero> getProfile(@PathVariable(required = true) Long id) {
		try {
			Hero profile = heroService.getProfile(id);
			return ResponseEntity.ok(profile);
		} catch (Exception e) {
			return new ResponseEntity<Hero>(HttpStatus.BAD_REQUEST);
		}
	}

}
