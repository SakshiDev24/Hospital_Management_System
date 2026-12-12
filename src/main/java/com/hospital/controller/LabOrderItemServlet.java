package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.LabOrderItemDao;
@WebServlet("/lab_order_items")
public class LabOrderItemServlet extends CrudServlet {
 public LabOrderItemServlet() { super(new LabOrderItemDao(), "lab_order_items", "lab_item_id", "lab_order_id:i", "test_id:i", "result_value:t", "status:v"); }
}
