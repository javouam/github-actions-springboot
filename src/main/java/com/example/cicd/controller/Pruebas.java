package com.example.cicd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pruebas")
public class Pruebas {

	public Pruebas() {
		// TODO Auto-generated constructor stub
	}
	
	
	@GetMapping("/")
	public String bienvenida() {
		return "Esto es una prueba de CI/CD";
	}

	
	@GetMapping("/saludos")
	public String saludos() {
		return "Saludos desde prueba de CI/CD";
	}

}
