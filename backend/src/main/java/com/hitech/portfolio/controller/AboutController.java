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
import com.hitech.portfolio.service.AboutService;

@RestController
@RequestMapping("/apiAbout")
@CrossOrigin("http://localhost:5173")
public class AboutController extends AbstractController {

	@Autowired
	AboutService aboutService;

	@GetMapping("/getAbout/{id}")
	public ResponseEntity<Hero> getAbout(@PathVariable(required = true) Long id) {
		try {
			Hero about = aboutService.getAbout(id);
			return ResponseEntity.ok(about);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Hero>(HttpStatus.BAD_REQUEST);
		}

	}

}
