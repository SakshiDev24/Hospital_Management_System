package com.hospital.dao;

/**
 * DAO for medical_records.
 * CRUD methods are inherited from BaseDAO.
 */
public class MedicalRecordDao extends BaseDao {
    public MedicalRecordDao() {
        super("medical_records", "record_id");
    }
}
