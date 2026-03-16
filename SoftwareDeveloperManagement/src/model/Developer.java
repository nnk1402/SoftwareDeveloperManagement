/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ADMIN
 */
public class Developer {
    private String devId, devName, programLanguague;
    private int salary;

    public Developer() {
    }

    public Developer(String devId, String devName, String programLanguague, int salary) {
        this.devId = devId;
        this.devName = devName;
        this.programLanguague = programLanguague;
        this.salary = salary;
    }

    public String getDevId() {
        return devId;
    }

    public String getDevName() {
        return devName;
    }

    public String getProgramLanguague() {
        return programLanguague;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return getDevId() + ", " + getDevName() + ", " + "[" + getProgramLanguague() + "]" + ", " + getSalary();
    }
    
}