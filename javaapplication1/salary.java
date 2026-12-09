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
public class salary {

    public static void main(String args[]) {
        Scanner imput=new Scanner(System.in);
        System.out.println("please enter your name:");
        String name=imput.nextLine();
        System.out.println("plese enter your age:");
        int age=imput.nextInt();
        System.out.println("plese enter salary:");
        int salary=imput.nextInt();
        int bill100 = salary/100;
        salary=salary %100;
        int bill50=salary/50;
        salary=salary%50;
        int bill20=salary/20;
        salary=salary%20;
        int bill10=salary/10;
        salary=salary%10;
        System.out.println("bill100:"+ bill100);
        System.out.println("bill50:" + bill50);
        System.out.println("bill20:" + bill20);
        System.out.println("bill10:" + bill10);
        imput.close();
    }
    
}
