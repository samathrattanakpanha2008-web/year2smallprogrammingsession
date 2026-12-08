/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework1;
import java.util.Scanner;
public class program4 {
    public static void main(String args[]) {
        Scanner input=new Scanner(System.in);
        int second,hour,min,pt;
        System.out.println("second:");
        second=input.nextInt();
        hour=second/3600;
        pt=second%3600;
        min=pt/60;
        int px=pt%60;
        System.out.printf("result=%ds=%02dh:%02dmn:%02ds\n",
                          second, hour, min, px);
        input.close();
        
    }
}
