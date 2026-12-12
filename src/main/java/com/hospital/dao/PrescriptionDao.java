package com.hospital.dao;

/**
 * DAO for prescriptions.
 * CRUD methods are inherited from BaseDAO.
 */
public class PrescriptionDao extends BaseDao {
    public PrescriptionDao() {
        super("prescriptions", "prescription_id");
    }
}
