package com.hospital.dao;

/**
 * DAO for doctors.
 * CRUD methods are inherited from BaseDAO.
 */
public class DoctorDao extends BaseDao {
    public DoctorDao() {
        super("doctors", "doctor_id");
    }
}
