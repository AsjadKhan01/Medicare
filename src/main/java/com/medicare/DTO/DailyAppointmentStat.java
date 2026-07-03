package com.medicare.DTO;

public class DailyAppointmentStat {
    private String day;       // "Mon", "Tue"...
    private long confirmed;
    private long pending;

    public DailyAppointmentStat(String day, long confirmed, long pending) {
        this.day = day;
        this.confirmed = confirmed;
        this.pending = pending;
    }

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public long getConfirmed() {
		return confirmed;
	}

	public void setConfirmed(long confirmed) {
		this.confirmed = confirmed;
	}

	public long getPending() {
		return pending;
	}

	public void setPending(long pending) {
		this.pending = pending;
	}
    
}
