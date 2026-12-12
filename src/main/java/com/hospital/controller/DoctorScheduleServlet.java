package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.DoctorScheduleDao;
@WebServlet("/doctor_schedules")
public class DoctorScheduleServlet extends CrudServlet {
 public DoctorScheduleServlet() { super(new DoctorScheduleDao(), "doctor_schedules", "schedule_id", new String[] { "doctor_id:i", "available_day:v", "start_time:h", "end_time:h"}); }
}
