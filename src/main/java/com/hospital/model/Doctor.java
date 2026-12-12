package com.hospital.model;

import java.math.BigDecimal;

public class Doctor {
    private int doctorId;
    private int userId;
    private int departmentId;
    private String specialization;
    private String qualification;
    private int experienceYears;
    private BigDecimal consultationFee;

    public Doctor() {
    }

    public Doctor(
            int doctorId,
            int userId,
            int departmentId,
            String specialization,
            String qualification,
            int experienceYears,
            BigDecimal consultationFee
    ) {
        this.doctorId = doctorId;
        this.userId = userId;
        this.departmentId = departmentId;
        this.specialization = specialization;
        this.qualification = qualification;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(BigDecimal consultationFee) {
        this.consultationFee = consultationFee;
    }
}