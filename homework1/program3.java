/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework1;
import java.util.Scanner;
public class program3 {
    public static void main(String args[]) {
       Scanner input=new Scanner(System.in);
       int id,rate,hour,salary;
       String name;
       System.out.println("id:");
       id=input.nextInt();
       input.nextLine();
       System.out.println("name:");
       name=input.nextLine();
       System.out.println("rate:");
       rate=input.nextInt();
       System.out.println("hour:");
       hour=input.nextInt();
       System.out.println("salary:");
       salary=input.nextInt();
       int income=salary+(rate*hour);
       System.out.println("===========================");
       System.out.println("id:" +id);
       System.out.println("name:" +name);
       System.out.println("rate:" +rate);
       System.out.println("hour:" +hour);
       System.out.println("salary:" +salary);
       System.out.println("income:" +income);
       input.close();
      
    }
}
