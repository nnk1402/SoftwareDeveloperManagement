/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import model.Project;
import tool.*;
/**
 *
 * @author ADMIN
 */
public class Projects extends ArrayList<Project> implements Workable<Project>{
    String pathFile = "projects.txt";
    boolean saved = true;

    public Projects() {
        readToFile();
    }
    
    //hàm addNew sẽ được truyền dữ liệu của object Developers để kiểm tra trùng ID
    public void addNew(Developers maindata) {
        String projectId = projectIdInput();
        maindata.listAll();
        String devId = maindata.devIdInput(false);
        String projectName = Inputter.inputAndCheck("Enter project name: ", Acceptable.FULLNAME, "Name cannot be empty");
        String duration = Inputter.inputAndCheck("Duration (Month): ", Acceptable.INTEGER, "Duration must be a positive integer of at least 1 month");
        LocalDate startDate = Reformatter.startDateInputter("Enter start day: ");
        this.add(new Project(projectId, devId, projectName, Integer.parseInt(duration), startDate));
        System.out.println("Project added successfully");
        this.saved = false;
    }

    @Override
    public void saveToFile() {
        if (!saved) FileUtils.saveToFile(pathFile, this, "Project's data saved successfully!!!");
        this.saved = true;
    }

    @Override
    public void readToFile() {
        String temp = "";
        try(BufferedReader br = new BufferedReader(new FileReader(new File(pathFile)))){
            while((temp = br.readLine()) != null){
                this.add(dataToObject(temp));
            }
        }
        catch(IOException e){
            System.out.println("Cannot read projects.txt");
        }
    }

    @Override
    public Project dataToObject(String s) {
        String[] words = s.split(",");
        return new Project(words[0], words[1].trim(), words[2].trim(), Integer.parseInt(words[3].trim()), LocalDate.parse(words[4].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }

    @Override
    public boolean isSaved() {
        return saved;
    }
    
    public boolean isDuplicatedId(String projectId){
        for (Project x : this){
            if (x.getProjectId().equals(projectId)) return true;
        }
        return false;
    }
    
    public String projectIdInput(){
        do{
            String projectId = Inputter.inputAndCheck("Enter project ID: ", Acceptable.PROJECTID, "Project ID must contain 6 charactes");
            if (projectId == null) return projectId;
            if (isDuplicatedId(projectId)){
                System.out.println("Project ID existed");
                continue;
            }
            else return projectId;
        }
        while (true);
    }
}