package com.hospital.dao;

/**
 * DAO for beds.
 * CRUD methods are inherited from BaseDAO.
 */
public class BedDao extends BaseDao {
    public BedDao() {
        super("beds", "bed_id");
    }
}
