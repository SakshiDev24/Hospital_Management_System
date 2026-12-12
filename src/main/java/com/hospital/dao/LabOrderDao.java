package com.hospital.dao;

/**
 * DAO for lab_orders.
 * CRUD methods are inherited from BaseDAO.
 */
public class LabOrderDao extends BaseDao {
    public LabOrderDao() {
        super("lab_orders", "lab_order_id");
    }
}
