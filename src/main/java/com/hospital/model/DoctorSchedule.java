package com.hospital.model;

import java.sql.Time;

public class DoctorSchedule {

    private int scheduleId;
    private int doctorId;
    private String availableDay;
    private Time startTime;
    private Time endTime;

    public DoctorSchedule() {
    }

    public DoctorSchedule(
            int scheduleId,
            int doctorId,
            String availableDay,
            Time startTime,
            Time endTime
    ) {
        this.scheduleId = scheduleId;
        this.doctorId = doctorId;
        this.availableDay = availableDay;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(int scheduleId) {
        this.scheduleId = scheduleId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getAvailableDay() {
        return availableDay;
    }

    public void setAvailableDay(String availableDay) {
        this.availableDay = availableDay;
    }

    public Time getStartTime() {
        return startTime;
    }

    public void setStartTime(Time startTime) {
        this.startTime = startTime;
    }

    public Time getEndTime() {
        return endTime;
    }

    public void setEndTime(Time endTime) {
        this.endTime = endTime;
    }
}