package com.hospital.model;

import java.sql.Timestamp;

public class AuditLog {

    private long logId;
    private Integer userId;
    private String action;
    private String tableName;
    private Integer recordId;
    private String details;
    private Timestamp createdAt;

    public AuditLog() {
    }

    public AuditLog(
            long logId,
            Integer userId,
            String action,
            String tableName,
            Integer recordId,
            String details,
            Timestamp createdAt
    ) {
        this.logId = logId;
        this.userId = userId;
        this.action = action;
        this.tableName = tableName;
        this.recordId = recordId;
        this.details = details;
        this.createdAt = createdAt;
    }

    public long getLogId() {
        return logId;
    }

    public void setLogId(long logId) {
        this.logId = logId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public Integer getRecordId() {
        return recordId;
    }

    public void setRecordId(Integer recordId) {
        this.recordId = recordId;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}