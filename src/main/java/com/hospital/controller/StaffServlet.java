package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.StaffDao;
@WebServlet("/staff")
public class StaffServlet extends CrudServlet {
 public StaffServlet() { super(new StaffDao(), "staff", "staff_id", new String[] { "user_id:i", "designation:v", "joining_date:d", "salary:n"}); }
}
