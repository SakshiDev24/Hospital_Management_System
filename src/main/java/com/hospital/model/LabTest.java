package com.hospital.model;

import java.math.BigDecimal;

public class LabTest {

    private int testId;
    private String testName;
    private String description;
    private BigDecimal testCharge;

    public LabTest() {
    }

    public LabTest(
            int testId,
            String testName,
            String description,
            BigDecimal testCharge
    ) {
        this.testId = testId;
        this.testName = testName;
        this.description = description;
        this.testCharge = testCharge;
    }

    public int getTestId() {
        return testId;
    }

    public void setTestId(int testId) {
        this.testId = testId;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getTestCharge() {
        return testCharge;
    }

    public void setTestCharge(BigDecimal testCharge) {
        this.testCharge = testCharge;
    }
}