package com.hospital.controller;
import jakarta.servlet.annotation.WebServlet;
import com.hospital.dao.InvoiceItemDao;
@WebServlet("/invoice_items")
public class InvoiceItemServlet extends CrudServlet {
 public InvoiceItemServlet() { super(new InvoiceItemDao(), "invoice_items", "invoice_item_id", "invoice_id:i", "item_description:v", "quantity:i", "unit_price:n", "amount:n"); }
}
