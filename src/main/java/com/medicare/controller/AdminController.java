package com.medicare.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.medicare.Service.AppointmentService;
import com.medicare.entities.Appointment;
import com.medicare.entities.Doctor;
import com.medicare.entities.Patient;
import com.medicare.repository.AppointmentRepo;
import com.medicare.repository.DoctorRepo;
import com.medicare.repository.PatientRepo;

@Controller
public class AdminController {

	@Autowired
	private DoctorRepo doctorRepo;
	@Autowired
	private PatientRepo patientRepo;
	@Autowired
	private AppointmentRepo appointmentRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private AppointmentService appointmentService;

	@GetMapping("/admin")
	public String admin(Model m) throws NullPointerException {

		long activeCount = doctorRepo.countByStatus("ACTIVE");
		long countPatient = this.patientRepo.count();
		long countAppointment = this.appointmentRepo.count();
		long countPendingAppointment = this.appointmentRepo.countByStatus("PENDING");

		m.addAttribute("activeCount", activeCount);
		m.addAttribute("countPatient", countPatient);
		m.addAttribute("countAppointment", countAppointment);
		m.addAttribute("countPendingAppointment", countPendingAppointment);

		m.addAttribute("title", "MediCare Admin");
		List<Doctor> doctors = doctorRepo.findAll();
		List<Patient> patient = this.patientRepo.findAll();
		List<Appointment> appointment = this.appointmentRepo.findAll();
		
		m.addAttribute("doctors", doctors);
		m.addAttribute("patient", patient);
		m.addAttribute("appointment", appointment);


		// Group doctors by department and count
		Map<String, Long> deptCounts = doctors.stream()
				.collect(Collectors.groupingBy(Doctor::getDepartment, Collectors.counting()));
		
		Map<List<Patient>, Long> deptCountsP = doctors.stream()
				.collect(Collectors.groupingBy(Doctor::getPatients, Collectors.counting()));
		
		m.addAttribute("deptCounts", deptCounts);
		m.addAttribute("allDeptCounts", deptCounts.size());

		return "admin/admin_panel";
	}

	@PostMapping("/admin/hire")
	public String hire(@RequestParam("name") String name, @RequestParam("department") String department,
			@RequestParam("exp") int experience, @RequestParam("hospital") String hospital,
			@RequestParam("email") String email, @RequestParam("password") String password, Model model) {

		Doctor doctor = new Doctor();
		doctor.setRole("DOCTOR");
		doctor.setStatus("ACTIVE");

		doctor.setName(name);
		doctor.setDepartment(department);
		doctor.setExperience(experience);
		doctor.setHospital(hospital);
		doctor.setEmail(email);
		doctor.setPassword(passwordEncoder.encode(password));

		this.doctorRepo.save(doctor);

		System.err.println(doctor);

		return "redirect:admin/admin_panel";
	}
	
	@GetMapping("/admin/api/weekly-stats")
	@ResponseBody
	public Map<String, Object> weeklyStats() {
		System.err.println(appointmentService.getWeeklyStats());
	    return appointmentService.getWeeklyStats();
	}

}
