package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.BedDao;
@WebServlet("/beds")
public class BedServlet extends CrudServlet {
 public BedServlet() { super(new BedDao(), "beds", "bed_id", "room_id:i", "bed_number:v", "status:v"); }
}
