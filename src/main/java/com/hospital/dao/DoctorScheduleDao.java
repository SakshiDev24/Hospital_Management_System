package com.hospital.dao;

/**
 * DAO for doctor_schedules.
 * CRUD methods are inherited from BaseDAO.
 */
public class DoctorScheduleDao extends BaseDao {
    public DoctorScheduleDao() {
        super("doctor_schedules", "schedule_id");
    }
}
