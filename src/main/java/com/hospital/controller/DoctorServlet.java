package com.hospital.controller;

import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.DoctorDao;

@WebServlet("/doctors")
public class DoctorServlet extends CrudServlet {

    public DoctorServlet() {
        super(
            new DoctorDao(),
            "doctors",
            "doctor_id",
            new String[] {
                "user_id:i",
                "department_id:i",
                "specialization:v",
                "qualification:v",
                "experience_years:i",
                "consultation_fee:n"
            }
        );
    }
}