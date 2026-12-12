package com.hospital.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Vital {

    private int vitalId;
    private int patientId;
    private Integer doctorId;
    private BigDecimal temperature;
    private String bloodPressure;
    private Integer pulseRate;
    private BigDecimal oxygenLevel;
    private BigDecimal weight;
    private Timestamp recordedAt;

    public Vital() {
    }

    public Vital(
            int vitalId,
            int patientId,
            Integer doctorId,
            BigDecimal temperature,
            String bloodPressure,
            Integer pulseRate,
            BigDecimal oxygenLevel,
            BigDecimal weight,
            Timestamp recordedAt
    ) {
        this.vitalId = vitalId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.temperature = temperature;
        this.bloodPressure = bloodPressure;
        this.pulseRate = pulseRate;
        this.oxygenLevel = oxygenLevel;
        this.weight = weight;
        this.recordedAt = recordedAt;
    }

    public int getVitalId() {
        return vitalId;
    }

    public void setVitalId(int vitalId) {
        this.vitalId = vitalId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public BigDecimal getTemperature() {
        return temperature;
    }

    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public Integer getPulseRate() {
        return pulseRate;
    }

    public void setPulseRate(Integer pulseRate) {
        this.pulseRate = pulseRate;
    }

    public BigDecimal getOxygenLevel() {
        return oxygenLevel;
    }

    public void setOxygenLevel(BigDecimal oxygenLevel) {
        this.oxygenLevel = oxygenLevel;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public Timestamp getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(Timestamp recordedAt) {
        this.recordedAt = recordedAt;
    }
}