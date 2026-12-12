package com.hospital.model;

import java.sql.Timestamp;

public class Diagnosis {

    private int diagnosisId;
    private int recordId;
    private int diseaseId;
    private String diagnosisNotes;
    private Timestamp diagnosedAt;

    public Diagnosis() {
    }

    public Diagnosis(
            int diagnosisId,
            int recordId,
            int diseaseId,
            String diagnosisNotes,
            Timestamp diagnosedAt
    ) {
        this.diagnosisId = diagnosisId;
        this.recordId = recordId;
        this.diseaseId = diseaseId;
        this.diagnosisNotes = diagnosisNotes;
        this.diagnosedAt = diagnosedAt;
    }

    public int getDiagnosisId() {
        return diagnosisId;
    }

    public void setDiagnosisId(int diagnosisId) {
        this.diagnosisId = diagnosisId;
    }

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public int getDiseaseId() {
        return diseaseId;
    }

    public void setDiseaseId(int diseaseId) {
        this.diseaseId = diseaseId;
    }

    public String getDiagnosisNotes() {
        return diagnosisNotes;
    }

    public void setDiagnosisNotes(String diagnosisNotes) {
        this.diagnosisNotes = diagnosisNotes;
    }

    public Timestamp getDiagnosedAt() {
        return diagnosedAt;
    }

    public void setDiagnosedAt(Timestamp diagnosedAt) {
        this.diagnosedAt = diagnosedAt;
    }
}