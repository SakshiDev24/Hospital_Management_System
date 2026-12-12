package com.hospital.dao;

/**
 * DAO for lab_order_items.
 * CRUD methods are inherited from BaseDAO.
 */
public class LabOrderItemDao extends BaseDao {
    public LabOrderItemDao() {
        super("lab_order_items", "lab_order_item_id");
    }
}
