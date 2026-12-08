/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;
public class newsalary {

    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        System.out.println("name:");
        String name=input.nextLine();
        System.out.println("id:");
        int id=input.nextInt();
        System.out.println("salary:");
        int salary=input.nextInt();
        int bill100=salary/100;
        salary=salary%100;
        int bill50=salary/50;
        salary=salary%50;
        int bill20=salary/20;
        salary=salary%20;
        int bill10=salary/10;
        salary=salary%10;
        int bill5=salary/5;
        salary=salary%5;
        int bill1=salary/1;
        salary=salary%1;
        System.out.println("bill100=" +bill100);
        System.out.println("bill50=" +bill50);
        System.out.println("bill20=" +bill20);
         System.out.println("bill10=" +bill10);
          System.out.println("bill5=" +bill5);
           System.out.println("bill1=" +bill1);
        input.close();
        
    }
}
