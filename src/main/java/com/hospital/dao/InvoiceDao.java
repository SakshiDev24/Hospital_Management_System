package com.hospital.dao;

/**
 * DAO for invoices.
 * CRUD methods are inherited from BaseDAO.
 */
public class InvoiceDao extends BaseDao {
    public InvoiceDao() {
        super("invoices", "invoice_id");
    }
}
