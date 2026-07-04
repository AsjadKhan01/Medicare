package com.medicare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medicare.entities.Appointment;
import com.medicare.entities.Doctor;
import com.medicare.entities.Patient;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepo extends JpaRepository<Appointment, Integer> {

	List<Appointment> findByPatientOrderBySlot_DateDescSlot_TimeDesc(Patient patient);

	List<Appointment> findByDoctor(Doctor doctor);

	List<Appointment> findByDoctorAndStatus(Doctor doctor, String status);

	long countByStatusAndDoctor_email(String status, String email);

	long countByStatus(String string);

	Appointment findById(int appointmentId);

	Long countByStatusAndSlot_DateBetween(String string, LocalDate date, LocalDate date2);


}
