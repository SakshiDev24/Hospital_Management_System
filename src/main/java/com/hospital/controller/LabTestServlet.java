package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.LabTestDao;
@WebServlet("/lab_tests")
public class LabTestServlet extends CrudServlet {
 public LabTestServlet() { super(new LabTestDao(), "lab_tests", "test_id", "test_name:v", "test_charge:n", "description:t"); }
}
