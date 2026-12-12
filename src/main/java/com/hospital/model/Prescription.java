package com.hospital.model;

import java.sql.Date;

public class Prescription {

    private int prescriptionId;
    private int recordId;
    private int doctorId;
    private Date prescriptionDate;
    private String instructions;

    public Prescription() {
    }

    public Prescription(
            int prescriptionId,
            int recordId,
            int doctorId,
            Date prescriptionDate,
            String instructions
    ) {
        this.prescriptionId = prescriptionId;
        this.recordId = recordId;
        this.doctorId = doctorId;
        this.prescriptionDate = prescriptionDate;
        this.instructions = instructions;
    }

    public int getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public Date getPrescriptionDate() {
        return prescriptionDate;
    }

    public void setPrescriptionDate(Date prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
}