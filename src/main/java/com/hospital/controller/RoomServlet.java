package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.RoomDao;
@WebServlet("/rooms")
public class RoomServlet extends CrudServlet {
 public RoomServlet() { super(new RoomDao(), "rooms", "room_id", "room_number:v", "room_type:v", "status:v"); }
}
