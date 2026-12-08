/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homeworkles1;
import java.util.Scanner;
public class incometax {
    public static void main(String args[]) {
        Scanner input=new Scanner(System.in);
        System.out.println("id:");
        int id=input.nextInt();
        input.nextLine();
        System.out.println("name:");
        String name=input.nextLine();
        System.out.println("salary:");
        int salary=input.nextInt();
        System.out.println("Rate");
        int rate=input.nextInt();
        System.out.println("hour:");
        int hour=input.nextInt();
        int income=salary+(rate*hour);
        double tax;
        if(income<=120){
            tax=0;
        }else if(income<=350){
            tax=(income-120)*0.04;
        }else if(income<=500){
            tax=(350-120)*0.04+(income-350)*0.07;
        }else if(income<=850){
            tax=(350-120)*0.04+(500-350)*0.07+(income-500)*0.09;
        }else
            tax=(350-120)*0.04+(500-350)*0.07+(income-500)*0.09+(income-850)*0.15;
        double pay=income-tax;
        System.out.println("=======information========");
        System.out.println("name:" +name);
        System.out.println("id:" +id);
        System.out.println("salary:" +salary);
        System.out.println("rate:" +rate);
        System.out.println("hour:" + hour);
        System.out.println("income:" + income);
        System.out.println("pay:" +pay);
        input.close();
    }
}
