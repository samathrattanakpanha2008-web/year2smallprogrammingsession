/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;
import java.util.Scanner;
public class program7 {

    public static void main(String args[]) {
        int reil,dollar,option;
     Scanner input=new Scanner(System.in);
     System.out.println("choose 1 option");
     System.out.println("1.reil to dollar");
     System.out.println("2.dollar to reil");
    
     do{
     System.out.println("option:");
            option=input.nextInt();
     switch(option){
         case 1:
             System.out.println("enter reil currency");
              reil=input.nextInt();
              dollar= reil/4000;
             System.out.println("dollar:" +dollar);
             break;
         case 2:
             System.out.println("enter dollar currency");
              dollar=input.nextInt();
              reil= dollar*4000;
              System.out.println("reil:" +reil);
              break;
         case 3:
             System.out.println("invalid");
        
                 
     }
     }while(option !=3);
     
           
    input.close();
     }
}
