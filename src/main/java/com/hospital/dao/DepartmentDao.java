package com.hospital.dao;

/**
 * DAO for departments.
 * CRUD methods are inherited from BaseDAO.
 */
public class DepartmentDao extends BaseDao {
    public DepartmentDao() {
        super("departments", "department_id");
    }
}
