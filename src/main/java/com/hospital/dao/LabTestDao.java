package com.hospital.dao;

/**
 * DAO for lab_tests.
 * CRUD methods are inherited from BaseDAO.
 */
public class LabTestDao extends BaseDao {
    public LabTestDao() {
        super("lab_tests", "lab_test_id");
    }
}
