package com.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Dept {
    @Id
    private int deptid;
    private String deptname;
    private String deptfloor;

    public int getDeptid() {
        return deptid;
    }

    public void setDeptid(int deptid) {
        this.deptid = deptid;
    }

    public String getDeptname() {
        return deptname;
    }

    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }

    public String getDeptfloor() {
        return deptfloor;
    }

    public void setDeptfloor(String deptfloor) {
        this.deptfloor = deptfloor;
    }

    @Override
    public String toString() {
        return "Dept{" +
                "deptid=" + deptid +
                ", deptname='" + deptname + '\'' +
                ", deptfloor='" + deptfloor + '\'' +
                '}';
    }
}
