package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.AppointmentDao;
@WebServlet("/appointments")
public class AppointmentServlet extends CrudServlet {
 public AppointmentServlet() { super(new AppointmentDao(), "appointments", "appointment_id", "patient_id:i", "doctor_id:i", "appointment_date:d", "appointment_time:h", "status:v"); }
}
