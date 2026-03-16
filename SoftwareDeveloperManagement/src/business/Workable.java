/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package business;

/**
 *
 * @author ADMIN
 * @param <T>
 */
public interface Workable<T> {
    public void saveToFile();
    public void readToFile();
    public T dataToObject(String s);
    public boolean isSaved();
}
