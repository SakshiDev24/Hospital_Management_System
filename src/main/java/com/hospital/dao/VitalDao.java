package com.hospital.dao;

/**
 * DAO for vitals.
 * CRUD methods are inherited from BaseDAO.
 */
public class VitalDao extends BaseDao {
    public VitalDao() {
        super("vitals", "vital_id");
    }
}
