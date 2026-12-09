/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework1;
import java.util.Scanner;
public class program2 {
    public static void main(String args[]) {
    Scanner input=new Scanner(System.in);
    int rec;
    double t,c,pai=3.14;
    int l,w,b,h,r;
    System.out.println("l:");
    l=input.nextInt();
    System.out.println("w:");
    w=input.nextInt();
    System.out.println("b:");
    b=input.nextInt();
    System.out.println("h:");
    h=input.nextInt();
    System.out.println("r:");
    r=input.nextInt();
    rec=l*w;
    c=pai*r*r;
    t=0.5*b*h;
    System.out.println("ractangle:" +rec);
    System.out.println("circle:" +c);
    System.out.println("triangle:" +t);
    input.close();
    
    
    }
}
