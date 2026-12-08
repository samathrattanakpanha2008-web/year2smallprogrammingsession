/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;
import java.util.Scanner;
public class program1 {
    public static void main(String args[]) {
     Scanner input=new Scanner(System.in);
     int a,b,c,min,max;
     System.out.println("a:");
     a=input.nextInt();
     System.out.println("b:");
     b=input.nextInt();
     System.out.println("c:");
     c=input.nextInt();
     if(a>b){
         min=b;
         max=a;
    }else
         max=b;
         min=a;
    if(min>c){
        min=c;
    }if(max<c){
        max=c;
    }
    System.out.println("max=" +max);
    System.out.println("min=" +min);
    input.close();
}
    }