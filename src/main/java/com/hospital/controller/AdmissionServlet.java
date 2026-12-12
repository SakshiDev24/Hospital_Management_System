package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.AdmissionDao;
@WebServlet("/admissions")
public class AdmissionServlet extends CrudServlet {
 public AdmissionServlet() { super(new AdmissionDao(), "admissions", "admission_id", "patient_id:i", "admitted_by:i", "bed_id:i", "admission_date:d", "discharge_date:d", "status:v"); }
}
