/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dispatcher;
import tool.Inputter;
import tool.Reformatter;
import business.*;
/**
 *
 * @author ADMIN
 */
public class Main {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Projects proj = new Projects();
        Developers dev = new Developers(proj);
        String choice = "1";
        while(choice.matches("^\\d+$")){
            System.out.println("----------- MENU -----------");
            System.out.println("1) Display all developers");
            System.out.println("2) Add new developer");
            System.out.println("3) Search developer");
            System.out.println("4) Update developer's salary");
            System.out.println("5) Display developers by language");
            System.out.println("6) Add new project");
            System.out.println("7) Display projects by developers");
            System.out.println("8) Display developer's experience");
            System.out.println("9) Remove developer");
            System.out.println("10) Display developers salary");
            System.out.println("11) Save data");
            System.out.println("Others: Quit program");
            System.out.print("Choose an option: ");
            choice = Inputter.option();
            switch(choice){
                case "1":
                    dev.listAll();
                    break;
                case "2":
                    dev.addNew();
                    break;
                case "3":
                    dev.listDevById();
                    break;
                case "4":
                    dev.update();
                    break;
                case "5":
                    dev.listAllByLanguage();
                    break;
                case "6":
                    proj.addNew(dev);
                    break;
                case "7":
                    dev.listProjectByDeveloper();
                    break;
                case "8":
                    dev.displayTotalExperience();
                    break;
                case "9":
                    dev.remove();
                    break;
                case "10":
                    dev.displaySortedList();
                    break;
                case "11":
                    dev.saveToFile();
                    proj.saveToFile();
                    break;
                default:
                    if (!dev.isSaved() || !proj.isSaved()){
                        if (Reformatter.saveOption()) {
                            dev.saveToFile();
                            proj.saveToFile();    
                        }
                    }
                    
            }
        }
    }
    
}