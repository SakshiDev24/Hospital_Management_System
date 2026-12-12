package com.hospital.model;

import java.math.BigDecimal;
import java.sql.Date;

public class Staff {

    private int staffId;
    private int userId;
    private String designation;
    private Date joiningDate;
    private BigDecimal salary;

    public Staff() {
    }

    public Staff(
            int staffId,
            int userId,
            String designation,
            Date joiningDate,
            BigDecimal salary
    ) {
        this.staffId = staffId;
        this.userId = userId;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.salary = salary;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
}