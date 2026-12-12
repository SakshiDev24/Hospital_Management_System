package com.hospital.dao;

/**
 * DAO for diseases.
 * CRUD methods are inherited from BaseDAO.
 */
public class DiseaseDao extends BaseDao {
    public DiseaseDao() {
        super("diseases", "disease_id");
    }
}
