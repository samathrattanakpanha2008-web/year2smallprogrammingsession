/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework1;
import java.util.Scanner;
public class program1 {
    public static void main(String args[]) {
        Scanner input=new Scanner(System.in);
        int a;
        int b;
        System.out.println("a:");
        a=input.nextInt();
        System.out.println("b:");
        b=input.nextInt();
        int add=a+b;
        int sub=a-b;
        int mul=a*b;
        int dev=a/b;
        System.out.println("add:" +add);
        System.out.println("sub:" +sub);
        System.out.println("mul:" +mul);
        System.out.println("dev:" +dev);
        input.close();
    }
}
