/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package practiceles1;
import java.util.Scanner;
public class practice3 {
    public static void main(String args[]) {
       Scanner input=new Scanner(System.in);
       double pai=3.14;
       System.out.println("Length:");
       int L=input.nextInt();
       System.out.println("width:");
       int W=input.nextInt();
       System.out.println("redius:");
       int R=input.nextInt();
       System.out.println("rectangle");
      int p1=2*(L+W);int a1=L*W;
      System.out.println("p: " + p1 + " a:" +a1);
      System.out.println("circle");
      double p2=2*R*pai; double a2=pai*R*R;
       System.out.println("p: " +  p2 + " a:" +a2);
       input.close();
    }
}
