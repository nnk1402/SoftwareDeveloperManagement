/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class Inputter {
    static Scanner sc = new Scanner(System.in);
    
    public static String inputAndCheck(String mess, String validater, String error){
        do{
            System.out.print(mess);
            String input = sc.nextLine().trim();
            if ( Acceptable.isValid(input, validater) ){
                //Nếu người dùng đang nhập tên thì reformat lại tên rồi trả dữ liệu
                if (validater.equals(Acceptable.FULLNAME)) return Reformatter.reformatName(input);
                else return input;
            }
            else System.out.println(error);
        }
        while(true);
    }
    
    public static String option(){
        String option = sc.nextLine();
        return option;
    }
}
