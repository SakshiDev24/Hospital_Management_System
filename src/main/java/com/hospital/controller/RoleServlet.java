package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.RoleDao;
@WebServlet("/roles")
public class RoleServlet extends CrudServlet {
 public RoleServlet() { super(new RoleDao(), "roles", "role_id", new String[] {"role_name:v", "description:v"}); }
}
