package com.hospital.model;

import java.sql.Timestamp;

public class Admission {

    private int admissionId;
    private int patientId;
    private int bedId;
    private int admittedBy;
    private Timestamp admissionDate;
    private Timestamp dischargeDate;
    private String admissionReason;
    private String status;

    public Admission() {
    }

    public Admission(
            int admissionId,
            int patientId,
            int bedId,
            int admittedBy,
            Timestamp admissionDate,
            Timestamp dischargeDate,
            String admissionReason,
            String status
    ) {
        this.admissionId = admissionId;
        this.patientId = patientId;
        this.bedId = bedId;
        this.admittedBy = admittedBy;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.admissionReason = admissionReason;
        this.status = status;
    }

    public int getAdmissionId() {
        return admissionId;
    }

    public void setAdmissionId(int admissionId) {
        this.admissionId = admissionId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getBedId() {
        return bedId;
    }

    public void setBedId(int bedId) {
        this.bedId = bedId;
    }

    public int getAdmittedBy() {
        return admittedBy;
    }

    public void setAdmittedBy(int admittedBy) {
        this.admittedBy = admittedBy;
    }

    public Timestamp getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(Timestamp admissionDate) {
        this.admissionDate = admissionDate;
    }

    public Timestamp getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(Timestamp dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public String getAdmissionReason() {
        return admissionReason;
    }

    public void setAdmissionReason(String admissionReason) {
        this.admissionReason = admissionReason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}