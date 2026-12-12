package com.hospital.dao;

/**
 * DAO for staff.
 * CRUD methods are inherited from BaseDAO.
 */
public class StaffDao extends BaseDao {
    public StaffDao() {
        super("staff", "staff_id");
    }
}
