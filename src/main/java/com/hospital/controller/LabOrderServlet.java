package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.LabOrderDao;
@WebServlet("/lab_orders")
public class LabOrderServlet extends CrudServlet {
 public LabOrderServlet() { super(new LabOrderDao(), "lab_orders", "lab_order_id", "patient_id:i",
		 "doctor_id:i", "order_date:d", "status:v"); }
}
