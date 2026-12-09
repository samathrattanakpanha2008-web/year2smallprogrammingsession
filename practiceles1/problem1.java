/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

package practiceles1;
import java.util.Scanner;
public class problem1 {
    public static void main(String args[]) {
       Scanner input=new Scanner(System.in);
       System.out.println("name:");
       String name=input.nextLine();
       System.out.println("id:");
       int id=input.nextInt();
       System.out.println("score:");
       float score=input.nextFloat();
       System.out.println("Sex:");
       char sex=input.next().charAt(0);
       input.close();
       
               
    }
}
