package com.hospital.dao;

/**
 * DAO for users.
 * CRUD methods are inherited from BaseDAO.
 */
public class UserDao extends BaseDao {
    public UserDao() {
        super("users", "user_id");
    }
}
