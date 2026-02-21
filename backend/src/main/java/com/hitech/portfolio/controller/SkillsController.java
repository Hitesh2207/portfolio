package com.hitech.portfolio.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hitech.portfolio.model.Skills;
import com.hitech.portfolio.service.SkillsService;

@RestController
@RequestMapping("/apiSkills")
public class SkillsController extends AbstractController {

	SkillsService skillsService;

	@GetMapping("/getSkills/{id}")
	public ResponseEntity<Skills> getSkills(@PathVariable Long id) {
		try {
			Skills skills = skillsService.getSkills(id);
			return ResponseEntity.ok(skills);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Skills>(HttpStatus.BAD_REQUEST);
		}

	}

}
