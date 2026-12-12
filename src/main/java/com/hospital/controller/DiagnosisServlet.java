package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.DiagnosisDao;
@WebServlet("/diagnoses")
public class DiagnosisServlet extends CrudServlet {
 public DiagnosisServlet() { super(new DiagnosisDao(), "diagnoses", "diagnosis_id", "record_id:i", "disease_id:i", "diagnosis_notes:t"); }
}
