/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;
import model.Project;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import model.Developer;
import tool.*;
/**
 *
 * @author ADMIN
 */
public class Developers extends ArrayList<Developer> implements Workable<Developer>{
    private String pathFile = "developers.txt";
    private boolean saved = true;
    private Projects proj = null;

    public Developers(Projects mainData) {
        readToFile();
        this.proj = mainData;
    }

    public void addNew() {
        String devId = devIdInput(true);
        String devName = Inputter.inputAndCheck("Enter developer name: ", Acceptable.FULLNAME, "The name cannot be empty and must contain at least two words and does not contain any special character");
        String programLanguage = Inputter.inputAndCheck("Enter program language: ", Acceptable.PROGRAM_LANGUAGE, "Programming language cannot be empty or contain numbers");
        String salary = Inputter.inputAndCheck("Enter salary (Minimum: 1000 USD): ", Acceptable.SALARY, "Salary must be a positive integer and at least 1000");
        this.add(new Developer(devId, devName, programLanguage, Integer.parseInt(salary)));
        System.out.println("DEVELOPER REGISTEREDD SUCCESSFULLY");
        this.saved = false;
    }
    
    public void update(){
        int index = 0;
        do{
            index = searchById();
        } 
        while (index == -1);
        String salary =Inputter.inputAndCheck("Enter salary (Minimum: 1000 USD): ", Acceptable.SALARY, "Salary must be a positive integer and at least 1000");
        this.get(index).setSalary(Integer.parseInt(salary));
        this.saved = false;
    }
    
    public void listAll() {
        System.out.println("--------------------------------------------------------------------");
        System.out.println(String.format("| %-6s | %-20s | %-17s | %-8s |", "ID", "Name", "Language", "Salary (USD)"));
        System.out.println("--------------------------------------------------------------------");
        for (Developer x : this){
            System.out.println(String.format("| %-6s | %-20s | %-17s | %-12d |", x.getDevId(), x.getDevName(), x.getProgramLanguague(), x.getSalary()));
        }
        System.out.println("--------------------------------------------------------------------");
    }
    
    public void listAllByLanguage(){
        String language = Inputter.inputAndCheck("Enter program language: ", Acceptable.PROGRAM_LANGUAGE, "invalid data");
        System.out.println("---------------------------------");
        System.out.println(String.format("| %-6s | %-20s |", "ID", "Name"));
        System.out.println("---------------------------------");
        for (Developer x : this){
            if (programLanguageContain(x.getProgramLanguague(), language)) System.out.println(String.format("| %-6s | %-20s |", x.getDevId(), x.getDevName()));
        }
        System.out.println("---------------------------------");
    }

    @Override
    public void saveToFile() {
        if (!saved) FileUtils.saveToFile(pathFile, this, "Developer's data saved successfully!!!");
        this.saved = true;
    }

    @Override
    public void readToFile() {
        String temp = "";
        try(BufferedReader br = new BufferedReader(new FileReader(new File(pathFile)))){
            while ((temp = br.readLine()) != null){
                this.add(dataToObject(temp));
            }
        }
        catch(IOException e){
            System.out.println("Cannot read Developers.txt");
        }
    }
    
    @Override
    public Developer dataToObject(String s) {
        String[] info = s.replace("]", "[").split("\\[");
        String[] subInfo = info[0].split(",");
        return new Developer(subInfo[0], subInfo[1].trim(), info[1], Integer.parseInt(info[2].replace(",", "").trim()));
    }
    
    @Override
    public boolean isSaved() {
        return saved;
    }
    
    public void remove(){
        int index = 0;
        do{
            index = searchById();
        } 
        while (index == -1);
        for (Project x : proj){
            if (x.getDevId().equals(this.get(index).getDevId())) {
                System.out.println("Cannot delete: Developer is assigned to projects");
                return;
            }
        }
        this.remove(index);
        System.out.println("Delete complete");
        this.saved = false;
    }
    
    public boolean programLanguageContain(String devLanguage, String language){
        String[] words = devLanguage.split(","); //Tách chuỗi bằng dấu ,
        for (String word : words){
            if (word.trim().equalsIgnoreCase(language.trim())) return true; //xóa khoảng cách 2 đầu để kiểm tra
        }
        return false;
    }
    
    public int searchById(){
        String devId = Inputter.inputAndCheck("Enter developer ID: ", Acceptable.DEVID, "Data is invalid");
        int index = -1;
        for (Developer x : this){
            index++;
            if (x.getDevId().equals(devId)) return index;
        }
        System.out.println("Developer ID not exist");
        return -1;
    }
    
    public void listDevById(){
        int index = 0;
        do{
            index = searchById();
        } 
        while (index == -1);
        System.out.println("--------------------------------------------------------------------");
        System.out.println(String.format("| %-6s | %-20s | %-17s | %-8s |", "ID", "Name", "Language", "Salary (USD)"));
        System.out.println("--------------------------------------------------------------------");
        System.out.println(String.format("| %-6s | %-20s | %-17s | %-12d |", this.get(index).getDevId(), this.get(index).getDevName(), this.get(index).getProgramLanguague(), this.get(index).getSalary()));
        System.out.println("--------------------------------------------------------------------");
    }
    
    public void displaySortedList(){
        List<Developer> clone = new ArrayList<>(this);
        clone.sort((a, b) -> {
            return Integer.compare(a.getSalary(), b.getSalary());
        });
        System.out.println("--------------------------------------------------------------------");
        System.out.println(String.format("| %-6s | %-20s | %-17s | %-8s |", "ID", "Name", "Language", "Salary (USD)"));
        System.out.println("--------------------------------------------------------------------");
        for (Developer x : clone){
            System.out.println(String.format("| %-6s | %-20s | %-17s | %-12d |", x.getDevId(), x.getDevName(), x.getProgramLanguague(), x.getSalary()));
        }
        System.out.println("--------------------------------------------------------------------");
    }
    
    public void listProjectByDeveloper(){
        for (Developer x : this){
            System.out.println(x.getDevName() + ": ");
            System.out.println("----------------------------------------------------------------------------");
            System.out.println(String.format("| %-10s | %-29s | %-14s | %-9s |", "Project ID", "Project Name", "Duration", "Start Date"));
            System.out.println("----------------------------------------------------------------------------");
            for (Project y : proj){
                if (y.getDevId().equals(x.getDevId())){
                    System.out.println(String.format("| %-10s | %-29s | %-14s | %-9s |", y.getProjectId(), y.getProjectName(), y.getDurationMonth() + " Months", y.getStartDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
                }
            }
            System.out.println("----------------------------------------------------------------------------");
        }
    }
    
    public boolean existDevId(String devId){
        for (Developer x : this){
            if (x.getDevId().equals(devId)) return true;
        }
        return false;
    }
    
    public void displayTotalExperience(){
        int index = 0;
        do{
            index = searchById();
        } 
        while (index == -1);
        System.out.println(this.get(index).getDevName() + ": ");
        int experience = 0;
        for (Project y : proj){
            if (this.get(index).getDevId().equals(y.getDevId())) experience += y.getDurationMonth();
        }
        if (experience == 0) System.out.println("Experience: " + experience); 
        else if (experience == 1) System.out.println("Experience: " + experience + " Month"); 
        else System.out.println("Experience: " + experience + " Months");
    }
    
    public String devIdInput(boolean add){
        do{
            String devId = Inputter.inputAndCheck("Enter developer ID (DEV + 3 digits): ", Acceptable.DEVID, "Invalid data");
            //Nếu đang trong chế độ đăng ký thì check trùng ID
            if (add && existDevId(devId)) {
                System.out.println("Developer ID existed");
                continue;
            }
            //Nếu không đang trong chế độ đăng ký thì check tồn tại của ID
            if (!add && !existDevId(devId)){
                System.out.println("Developer ID not existed");
                continue;
            }
            return devId;
        }
        while (true);
    }
}