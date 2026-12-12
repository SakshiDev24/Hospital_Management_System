package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.MedicalRecordDao;
@WebServlet("/medical_records")
public class MedicalRecordServlet extends CrudServlet {
 public MedicalRecordServlet() { super(new MedicalRecordDao(), "medical_records", "record_id", "patient_id:i", "doctor_id:i", "appointment_id:i", "symptoms:t", "examination_notes:t", "treatment_notes:t"); }
}
