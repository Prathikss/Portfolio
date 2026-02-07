package com.tap.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

	@RequestMapping("/")
	String firstRequest() {

		return "test";
	}

	@RequestMapping("/projects")
	String showProjects() {
		return "projects.html";
	}

	@RequestMapping("/Education")
	String showEducation() {
		return "education.html";
	}

	@RequestMapping("/")
	String showContacts() {

		return "contacts.html";
	}
}
