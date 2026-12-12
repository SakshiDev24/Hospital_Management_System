package com.hospital.dao;

/**
 * DAO for medicines.
 * CRUD methods are inherited from BaseDAO.
 */
public class MedicineDao extends BaseDao {
    public MedicineDao() {
        super("medicines", "medicine_id");
    }
}
