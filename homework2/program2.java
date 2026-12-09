/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;
import java.util.Scanner;
public class program2 {
    public static void main(String args[]) {
       Scanner input=new Scanner(System.in);
       int a,b,c;
       double x1,x2,delta;
       System.out.println("a:");
       a=input.nextInt();
       System.out.println("b:");
       b=input.nextInt();
       System.out.println("c:");
       c=input.nextInt();
       if(a==0){
           if(b==0){
               if(c==0){
               System.out.println("equation have many root");
           
       }else{
               System.out.println("invalid");
           }
       }else{
           x1=-1.0*c/b;
           System.out.println("x1:" +x1);
       }
       }
       
       else{
               delta=b*b-4*a*c;
               if(delta>0){
               x1=(-b+Math.sqrt(delta))/(2*a);
               x2=(-b-Math.sqrt(delta))/(2*a);
                       System.out.println("x1:" +x1);
                       System.out.println("x2:" +x2);
               }else if(delta==0){
               x1=-b/(2.0*a);
               System.out.println("x:" +x1);
               }else{
               System.out.println("no root");
               }
               }input.close();
       
           
    }
    }
