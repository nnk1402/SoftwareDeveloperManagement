/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author ADMIN
 */
public class Project {
    private String projectId, devId, projectName;
    private int durationMonth;
    private LocalDate startDate;

    public Project() {
    }

    public Project(String projectId, String devId, String projectName,int durationMonth, LocalDate startDate) {
        this.projectId = projectId;
        this.devId = devId;
        this.projectName = projectName;
        this.durationMonth = durationMonth;
        this.startDate = startDate;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getDevId() {
        return devId;
    }
    
    public String getProjectName(){
        return projectName;
    }

    public int getDurationMonth() {
        return durationMonth;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    @Override
    public String toString() {
        return getProjectId() + ", " + getDevId() + ", " + getProjectName() + ", " + getDurationMonth() + ", " + getStartDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
    
}