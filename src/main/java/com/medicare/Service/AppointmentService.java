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
	    List<Long> seen = new ArrayList<>();
	    List<Long> pending = new ArrayList<>();
	    List<Long> confirm = new ArrayList<>();
	    List<Long> reject = new ArrayList<>();


	    for (int i = 6; i >= 0; i--) {
	        LocalDate date = LocalDate.now().minusDays(i);
	        days.add(date.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.ENGLISH));
	        seen.add(appointmentRepo.countByStatusAndSlot_DateBetween("SEEN", date, date));
	        pending.add(appointmentRepo.countByStatusAndSlot_DateBetween("PENDING", date, date));
	        confirm.add(appointmentRepo.countByStatusAndSlot_DateBetween("CONFIRM", date, date));
	        reject.add(appointmentRepo.countByStatusAndSlot_DateBetween("REJECT", date, date));

	    }

	    Map<String, Object> data = new HashMap<>();
	    data.put("days", days);
	    data.put("seen", seen);
	    data.put("pending", pending);
	    data.put("confirm", confirm);
	    data.put("reject", reject);

	    return data;
	}
}
