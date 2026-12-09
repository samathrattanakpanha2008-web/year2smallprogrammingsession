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
public class input {
input(){
Scanner input= new Scanner(System.in);        
        System.out.println("welcome to input");
        System.out.println("please input your data here");
        System.out.println("please enter your name:");
        String name=input.nextLine();
        System.out.println("plese enter your code:");
        //java: input.nextline();
        //name=input.nextLine();
        int code=input.nextInt();
        System.out.println("please enter your salary:");
        float salary=input.nextFloat();
        System.out.println("plase enter your sex:");
        char sex=input.next().charAt(0);
        input.close();}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        new input();
        // TODO code application logic here
    }
}
