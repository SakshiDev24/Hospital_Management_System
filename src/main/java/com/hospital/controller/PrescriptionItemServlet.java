package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.PrescriptionItemDao;
@WebServlet("/prescription_items")
public class PrescriptionItemServlet extends CrudServlet {
 public PrescriptionItemServlet() { super(new PrescriptionItemDao(), "prescription_items", "prescription_item_id",
		 "prescription_id:i", "medicine_id:i", "dosage:v", "frequency:v", "duration:v"); }
}
