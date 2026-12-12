package com.hospital.dao;

/**
 * DAO for prescription_items.
 * CRUD methods are inherited from BaseDAO.
 */
public class PrescriptionItemDao extends BaseDao {
    public PrescriptionItemDao() {
        super("prescription_items", "prescription_item_id");
    }
}
