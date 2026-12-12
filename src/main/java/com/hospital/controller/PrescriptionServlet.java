package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.PrescriptionDao;
@WebServlet("/prescriptions")
public class PrescriptionServlet extends CrudServlet {
 public PrescriptionServlet() { super(new PrescriptionDao(), "prescriptions", "prescription_id", "record_id:i", "doctor_id:i", "prescription_date:d", "instructions:t"); }
}
