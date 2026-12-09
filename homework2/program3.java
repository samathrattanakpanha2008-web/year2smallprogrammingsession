/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

package homework2;

import java.util.Scanner;

public class program3 {

    public static void main(String args[]) {
       Scanner input=new Scanner(System.in);
       int math,com,eng,avg;
       System.out.println("math:");
       math=input.nextInt();
       System.out.println("com:");
       com=input.nextInt();
       System.out.println("eng:");
       eng=input.nextInt();
       avg=(math+com+eng)/3;
       checkgrade(math,"math");
       checkgrade(com,"com");
       checkgrade(eng,"eng");
       checkgrade(avg,"avg");
       input.close();
       }public static void checkgrade(int score,String subject){
    char grade;
          
    if(score<0 || score>100) {
        System.out.println("Invalid");
        return;
    }
    else if(score<=49) {
        grade='F';
    }
    else if(score<=59) {
        grade='E';
    }
    else if(score<=69) {
        grade='D';
    }
    else if(score<=79) {
        grade='C';
    }
    else if(score<=89) {
        grade='B';
    }
    else {
        grade='A';
    }

    System.out.println("Your " + subject + " test grade is: " + grade);
}
   
}
    

