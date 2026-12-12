package com.hospital.dao;

/**
 * DAO for patients.
 * CRUD methods are inherited from BaseDAO.
 */
public class PatientDao extends BaseDao {
    public PatientDao() {
        super("patients", "patient_id");
    }
}
