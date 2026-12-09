/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package practiceles2;
import java.util.Scanner;
public class practice1 {
public static void main(String args[]) {
    Scanner input=new Scanner(System.in);
    System.out.println("Name:");
    String name=input.nextLine();
    System.out.println("id:");
    int id=input.nextInt();
    System.out.println("salary:");
    int salary=input.nextInt();
    System.out.println("rate:");
    int rate=input.nextInt();
    System.out.println("hour:");
    int hour=input.nextInt();
    int total=salary+(hour*rate);
    int tax=0;
    if(total<=170){
        tax=total*0/100;
    }else if(total<=350){
        tax=total*3/100;
    }else if(total<=560){
        tax=total*5/100;
    }else{
        tax=total*7/100;
    }
    int income=total-tax;
    System.out.println("name:" +name);
    System.out.println("id:" +id);
    System.out.println("total:" +total);
    System.out.println("income:" +income);
    input.close();
            
       
    }
}
