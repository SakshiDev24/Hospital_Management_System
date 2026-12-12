package com.hospital.dao;

/**
 * DAO for invoice_items.
 * CRUD methods are inherited from BaseDAO.
 */
public class InvoiceItemDao extends BaseDao {
    public InvoiceItemDao() {
        super("invoice_items", "invoice_item_id");
    }
}
