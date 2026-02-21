package com.hitech.portfolio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Hero")
public class About {

	@Id
	Long id;

	@MapsId
	@OneToOne
	@JoinColumn(name = "id")
	Hero hero;

	@Column(name = "about")
	String about;

}
