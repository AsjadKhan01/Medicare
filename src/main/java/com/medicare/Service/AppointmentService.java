package com.medicare.Service;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medicare.repository.AppointmentRepo;


@Service
public class AppointmentService {

	@Autowired
	AppointmentRepo appointmentRepo;
	
	public Map<String, Object> getWeeklyStats() {
	    List<String> days = new ArrayList<>();
	    List<Long> confirmed = new ArrayList<>();
	    List<Long> pending = new ArrayList<>();

	    for (int i = 6; i >= 0; i--) {
	        LocalDate date = LocalDate.now().minusDays(i);
	        days.add(date.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.ENGLISH));
	        confirmed.add(appointmentRepo.countByStatusAndSlot_DateBetween("CONFIRM", date, date));
	        pending.add(appointmentRepo.countByStatusAndSlot_DateBetween("PENDING", date, date));
	    }

	    Map<String, Object> data = new HashMap<>();
	    data.put("days", days);
	    data.put("confirmed", confirmed);
	    data.put("pending", pending);
	    return data;
	}
}
