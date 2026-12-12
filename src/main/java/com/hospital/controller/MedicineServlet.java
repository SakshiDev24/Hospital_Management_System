package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.MedicineDao;
@WebServlet("/medicines")
public class MedicineServlet extends CrudServlet {
 public MedicineServlet() { super(new MedicineDao(), "medicines", "medicine_id", "name:v", "stock:i", "unit_price:n", "expiry_date:d"); }
}
