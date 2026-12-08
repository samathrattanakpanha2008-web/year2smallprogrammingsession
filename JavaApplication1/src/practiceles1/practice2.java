/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package practiceles1;
import java.util.Scanner;
public class practice2 {
    public static void main(String args[]) {
        Scanner input=new Scanner(System.in);
        System.out.println("a:");
        int a=input.nextInt();
        System.out.println("b:");
        int b=input.nextInt();
        int sum=a+b;
        int neg=a-b;
        int mul=a*b;
        float dev=a/b;
        System.out.println("sum=" +sum);
        System.out.println("neg:" +neg);
        System.out.println("mul:" +mul);
        System.out.println("dev:" +dev);
        input.close();
    }
}
