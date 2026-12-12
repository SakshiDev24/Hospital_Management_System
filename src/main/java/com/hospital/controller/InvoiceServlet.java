package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.InvoiceDao;
@WebServlet("/invoices")
public class InvoiceServlet extends CrudServlet {
 public InvoiceServlet() { super(new InvoiceDao(), "invoices", "invoice_id", "patient_id:i", "invoice_date:d", "total_amount:n", "status:v"); }
}
