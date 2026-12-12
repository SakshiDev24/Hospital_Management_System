package com.hospital.model;

import java.sql.Timestamp;

public class LabOrder {

    private int labOrderId;
    private int patientId;
    private int doctorId;
    private Timestamp orderDate;
    private String status;

    public LabOrder() {
    }

    public LabOrder(
            int labOrderId,
            int patientId,
            int doctorId,
            Timestamp orderDate,
            String status
    ) {
        this.labOrderId = labOrderId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.orderDate = orderDate;
        this.status = status;
    }

    public int getLabOrderId() {
        return labOrderId;
    }

    public void setLabOrderId(int labOrderId) {
        this.labOrderId = labOrderId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}