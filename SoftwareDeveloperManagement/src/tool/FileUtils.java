/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tool;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class FileUtils {
    public static <T> void saveToFile(String pathFile, List<T> entity, String successMessage){
        //Tự động đóng luồng nếu ném exception
        try (FileWriter fw = new FileWriter(pathFile);) {
            for (T x : entity){
                fw.write(x.toString() + "\n");
            }
            System.out.println(successMessage);
        } catch (IOException ex) {
            System.out.println("SAVE FAILED");
        }
    }
}
