package com.hospital.dao;

/**
 * DAO for payments.
 * CRUD methods are inherited from BaseDAO.
 */
public class PaymentDao extends BaseDao {
    public PaymentDao() {
        super("payments", "payment_id");
    }
}
