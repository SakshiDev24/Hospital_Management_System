package com.hospital.dao;

/**
 * DAO for audit_logs.
 * CRUD methods are inherited from BaseDAO.
 */
public class AuditLogDao extends BaseDao {
    public AuditLogDao() {
        super("audit_logs", "log_id");
    }
}
