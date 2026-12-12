package com.hospital.dao;

/**
 * DAO for roles.
 * CRUD methods are inherited from BaseDAO.
 */
public class RoleDao extends BaseDao {
    public RoleDao() {
        super("roles", "role_id");
    }
}
