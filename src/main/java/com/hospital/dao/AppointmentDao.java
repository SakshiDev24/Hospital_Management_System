package com.hospital.dao;

/**
 * DAO for appointments.
 * CRUD methods are inherited from BaseDAO.
 */
public class AppointmentDao extends BaseDao {
    public AppointmentDao() {
        super("appointments", "appointment_id");
    }
}
