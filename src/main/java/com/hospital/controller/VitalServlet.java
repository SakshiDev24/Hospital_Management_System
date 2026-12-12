package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.VitalDao;
@WebServlet("/vitals")
public class VitalServlet extends CrudServlet {
 public VitalServlet() { super(new VitalDao(), "vitals", "vital_id", "patient_id:i", "temperature:n", "blood_pressure:v", "pulse_rate:i", "recorded_at:d"); }
}
