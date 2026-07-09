package com.medicare.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.medicare.entities.Patient;
import com.medicare.repository.PatientRepo;

@Controller
public class AuthController {
@Autowired
private PatientRepo patientRepo;
@Autowired
private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage(Model m, Principal principal) throws NullPointerException {
		m.addAttribute("activePage", "login");
		if(principal != null) {
		m.addAttribute("loginUsername", this.patientRepo.findByEmail(principal.getName()).getName());	
		}

        return "login"; // templates/login.html
    }

    @GetMapping("/signUp")
	public String signUp(Model m, Principal principal) throws NullPointerException{
		m.addAttribute("title", "Please SignUp");
		m.addAttribute("activePage", "signUp");
		if(principal != null)
		m.addAttribute("loginUsername", this.patientRepo.findByEmail(principal.getName()).getName());

		return "/signUp";
	}

    	@PostMapping("/register")
	public String patientRegister(@RequestParam("name") String name, @RequestParam("email") String email,
			@RequestParam("password") String password, Model m, Principal principal) {

		// Check email already exist to nhi karta
		if (patientRepo.findByEmail(email) != null) {
			m.addAttribute("error", "Email already registered. Try logging in.");
		}

		Patient patient = new Patient();
		patient.setName(name);
		patient.setEmail(email);
		patient.setPassword(this.passwordEncoder.encode(password));
		patient.setStatus("ACTIVE");
		patient.setTotalVisit(0);
		patient.setRole("PATIENT");

		this.patientRepo.save(patient);

		return "/patient/signUp";
	}
}
