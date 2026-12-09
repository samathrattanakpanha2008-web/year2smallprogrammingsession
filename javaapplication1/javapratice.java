/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class javapratice {
javapratice(){  Scanner input=new Scanner(System.in);
        System.out.println("welcome to practice");
        System.out.println("name:");
        String name=input.nextLine();
        System.out.println("code:");
        int code=input.nextInt();
        System.out.println("salary:");
        float salary=input.nextFloat();
        System.out.println("Sex:");
        char sex=input.next().charAt(0);
        input.close();}
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
      new javapratice();
        
         
    }
}
