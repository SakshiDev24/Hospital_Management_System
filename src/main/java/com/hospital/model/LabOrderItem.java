package com.hospital.model;

import java.sql.Timestamp;

public class LabOrderItem {

    private int labItemId;
    private int labOrderId;
    private int testId;
    private String resultValue;
    private String resultNotes;
    private Timestamp resultDate;
    private String status;

    public LabOrderItem() {
    }

    public LabOrderItem(
            int labItemId,
            int labOrderId,
            int testId,
            String resultValue,
            String resultNotes,
            Timestamp resultDate,
            String status
    ) {
        this.labItemId = labItemId;
        this.labOrderId = labOrderId;
        this.testId = testId;
        this.resultValue = resultValue;
        this.resultNotes = resultNotes;
        this.resultDate = resultDate;
        this.status = status;
    }

    public int getLabItemId() {
        return labItemId;
    }

    public void setLabItemId(int labItemId) {
        this.labItemId = labItemId;
    }

    public int getLabOrderId() {
        return labOrderId;
    }

    public void setLabOrderId(int labOrderId) {
        this.labOrderId = labOrderId;
    }

    public int getTestId() {
        return testId;
    }

    public void setTestId(int testId) {
        this.testId = testId;
    }

    public String getResultValue() {
        return resultValue;
    }

    public void setResultValue(String resultValue) {
        this.resultValue = resultValue;
    }

    public String getResultNotes() {
        return resultNotes;
    }

    public void setResultNotes(String resultNotes) {
        this.resultNotes = resultNotes;
    }

    public Timestamp getResultDate() {
        return resultDate;
    }

    public void setResultDate(Timestamp resultDate) {
        this.resultDate = resultDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}