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
public class program2 {
    public static void main(String args[]) {
        Scanner input=new Scanner(System.in);
        String name;int age;int tell;char sex;float Score;
        System.out.println("please enter your information");
        System.out.println("please enter your name:");
        name=input.nextLine();
        System.out.println("please enter your age:");
        age=input.nextInt();
        System.out.println("please enter your phone number:");
        tell=input.nextInt();
        System.out.println("please enter your sex:");
        sex=input.next().charAt(0);
        System.out.println("please enter your score:");
        Score=input.nextFloat();
        input .close();
                
        // TODO code application logic here
    }
}
