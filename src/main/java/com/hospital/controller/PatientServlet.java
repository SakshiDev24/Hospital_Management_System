package com.hospital.controller;

import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.PatientDao;

@WebServlet("/patients")
public class PatientServlet extends CrudServlet {

    private static final long serialVersionUID = 1L;

    public PatientServlet() {
        super(
            new PatientDao(),
            "patients",
            "patient_id",
            "patient_code:v",
            "full_name:v",
            "gender:v",
            "date_of_birth:d",
            "blood_group:v",
            "address:v",
            "emergency_contact:v"
        );
    }
}