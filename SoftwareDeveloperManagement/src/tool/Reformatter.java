/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class Reformatter {
    static Scanner sc = new Scanner(System.in);
    public static LocalDate startDateInputter(String mess){
        do{
            System.out.print(mess); String input = reformatDate(sc.nextLine().trim());
            try{
                LocalDate startDate = LocalDate.parse(input, DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT));
                if (startDate.isAfter(LocalDate.now())) return startDate;
                else System.out.println("Start Date must in the future");
            }
            catch (DateTimeParseException e){
                System.out.println("Data is invalid");
            }
        }
        while (true);
    }
    
    public static String reformatDate(String s){
        if (!s.matches("^\\d{1,2}/\\d{1,2}/\\d{4}$")) return s;
        String[] words = s.split("/");
        if (words[0].length() == 1) words[0] = "0" + words[0];
        if (words[1].length() == 1) words[1] = "0" + words[1];
        return words[0] + "/" + words[1] + "/" + words[2];
    }
    
    public static String reformatName(String s){
        String[] words = s.split(" ");
        String result = "";
        for (String word : words){
            word = word.toUpperCase().charAt(0) + word.toLowerCase().substring(1);
            result += word + " ";
        }
        return result.trim();   
    }
    
    public static boolean saveOption(){
        while (true){
            System.out.print("Do you want to save the changes before exiting? (Y/N): ");
            String input = sc.nextLine().trim();
            if (input.equals("Y") || input.equals("y")) return true;
            if (input.equals("N") || input.equals("n")) return false;
            else System.out.println("Invalid option");
        }
    }
}