/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tool;

/**
 *
 * @author ADMIN
 */
public interface Acceptable {
    public final String INTEGER = "^[1-9][0-9]?+$";
    public final String DEVID = "^DEV\\d{3}$";
    public final String PROJECTID = "^.{6}$";
    public final String FULLNAME = "^[A-Z a-z]{2,}$";
    public final String SALARY = "^[1-9]\\d{3,}$";
    public final String PROGRAM_LANGUAGE = "[A-Za-z\\p{Punct}, ]+";
    
    public static boolean isValid(String s, String regex){
        return s.matches(regex);
    }
}
