package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.DepartmentDao;
@WebServlet("/departments")
public class DepartmentServlet extends CrudServlet {
 public DepartmentServlet() { super(new DepartmentDao(), "departments", "department_id", new String[] { "department_name:v", "description:v"} ); }
}
