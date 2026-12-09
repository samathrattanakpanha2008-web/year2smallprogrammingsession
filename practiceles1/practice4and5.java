/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package practiceles1;
import java.util.Scanner;
public class practice4and5 {
    public static void main(String args[]) {
       Scanner input=new Scanner(System.in);
       System.out.println("Name:");
       String name=input.nextLine();
       System.out.println("salary:");
       int salary=input.nextInt();
       System.out.println("Rate:");
       int rate=input.nextInt();
       System.out.println("hour:");
       int hour=input.nextInt();
       int total=salary+(hour*rate);
       System.out.println("total: " + total );
       int bill100=total/100;
       total=total%100;
       int bill50=total/50;
       total=total%50;
       int bill20=total/20;
       total=total%20;
       int bill10=total/10;
       total=total%10;
       int bill5=total/5;
       total=total%5;
       int bill1=total/1;
       total=total%1;
       System.out.println("bill100:" +bill100);
       System.out.println("bill50:" +bill50);
       System.out.println("bill20:" +bill20);
       System.out.println("bill10:" +bill10);
       System.out.println("bill5:" +bill5);
       System.out.println("bill1:" +bill1);
       input.close();
       
       
    }
}
