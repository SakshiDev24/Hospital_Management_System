package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.DiseaseDao;
@WebServlet("/diseases")
public class DiseaseServlet extends CrudServlet {
 public DiseaseServlet() { super(new DiseaseDao(), "diseases", "disease_id", "disease_name:v", "description:t"); }
}
