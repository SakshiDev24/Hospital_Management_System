package com.hospital.dao;

/**
 * DAO for diagnoses.
 * CRUD methods are inherited from BaseDAO.
 */
public class DiagnosisDao extends BaseDao {
    public DiagnosisDao() {
        super("diagnoses", "diagnosis_id");
    }
}
