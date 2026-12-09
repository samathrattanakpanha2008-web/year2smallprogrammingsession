/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework1; 
import java.util.Scanner;
public class program5 {
public static void main(String args[]) {
        int salary,b100,b50,b20,b10,b5,b1;
        Scanner input=new Scanner(System.in);
        System.out.println("salary:");
        salary=input.nextInt();
        System.out.println("salary:" +salary);
        b100=salary/100;
        salary=salary%100;
        b50=salary/50;
        salary=salary%50;
        b20=salary/20;
        salary=salary%20;
        b10=salary/10;
        salary=salary%10;
        b5=salary/5;
        salary=salary%5;
        b1=salary/1;
        salary=salary%1;
        
        System.out.println("b100:" +b100);
        System.out.println("b50:" +b50);
        System.out.println("b20:" +b20);
        System.out.println("b10:" +b10);
        System.out.println("b5:" +b5);
        System.out.println("b1:" +b1);
        input.close();
    }
}
