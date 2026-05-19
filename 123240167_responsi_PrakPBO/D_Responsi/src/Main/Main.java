package Main;

import View.Beasiswa.ViewData;
import controller.Controll;
/**
 * Identitas:
 * Kelas: IF-D
 * NIM  : 123240167 
 * Nama : Hafizd Sidiq Abdurrahman
 */
public class Main {
    public static void main(String[] args) {
        try{
            ViewData view= new ViewData();
            view.setVisible(true);
            view.setLocationRelativeTo(null);
            
            Controll controll= new Controll(view);
            
        }catch(Exception e){
            System.out.println("Error");
        }
    }
}