package com.hospital.dao;

/**
 * DAO for admissions.
 * CRUD methods are inherited from BaseDAO.
 */
public class AdmissionDao extends BaseDao {
    public AdmissionDao() {
        super("admissions", "admission_id");
    }
}
