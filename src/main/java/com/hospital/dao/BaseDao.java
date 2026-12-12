package com.hospital.dao;

import java.sql.*;
import java.util.*;

import com.hospital.util.DBConnection;

/**
 * Reusable JDBC CRUD base class.
 * Child DAO classes provide their table name and primary-key column.
 * Data is represented as column-name/value maps to keep this layer reusable.
 */
public abstract class BaseDao {
    private final String tableName;
    private final String primaryKey;

    protected BaseDao(String tableName, String primaryKey) {
        this.tableName = tableName;
        this.primaryKey = primaryKey;
    }

    public int insert(Map<String, Object> values) throws SQLException {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("Insert values cannot be empty.");
        }

        String columns = String.join(", ", values.keySet());
        String placeholders = String.join(", ", Collections.nCopies(values.size(), "?"));
        String sql = "INSERT INTO " + tableName + " (" + columns + ") VALUES (" + placeholders + ")";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            int index = 1;
            for (Object value : values.values()) {
                ps.setObject(index++, value);
            }
            int affected = ps.executeUpdate();
            if (affected > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) return keys.getInt(1);
                }
            }
            return affected;
        }
    }

    public Map<String, Object> findById(Object id) throws SQLException {
        String sql = "SELECT * FROM " + tableName + " WHERE " + primaryKey + " = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rowToMap(rs) : null;
            }
        }
    }

    public List<Map<String, Object>> findAll() throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) rows.add(rowToMap(rs));
        }
        return rows;
    }

    public boolean update(Object id, Map<String, Object> values) throws SQLException {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("Update values cannot be empty.");
        }
        StringJoiner assignments = new StringJoiner(", ");
        for (String column : values.keySet()) assignments.add(column + " = ?");
        String sql = "UPDATE " + tableName + " SET " + assignments + " WHERE " + primaryKey + " = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            int index = 1;
            for (Object value : values.values()) ps.setObject(index++, value);
            ps.setObject(index, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(Object id) throws SQLException {
        String sql = "DELETE FROM " + tableName + " WHERE " + primaryKey + " = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setObject(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Map<String, Object> rowToMap(ResultSet rs) throws SQLException {
        Map<String, Object> row = new LinkedHashMap<>();
        ResultSetMetaData meta = rs.getMetaData();
        for (int i = 1; i <= meta.getColumnCount(); i++) {
            row.put(meta.getColumnLabel(i), rs.getObject(i));
        }
        return row;
    }
}
