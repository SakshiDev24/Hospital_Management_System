package com.hospital.dao;

/**
 * DAO for rooms.
 * CRUD methods are inherited from BaseDAO.
 */
public class RoomDao extends BaseDao {
    public RoomDao() {
        super("rooms", "room_id");
    }
}
