package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.PaymentDao;
@WebServlet("/payments")
public class PaymentServlet extends CrudServlet {
 public PaymentServlet() { super(new PaymentDao(), "payments", "payment_id", "invoice_id:i", "amount:n", "payment_date:d", "payment_method:v"); }
}
