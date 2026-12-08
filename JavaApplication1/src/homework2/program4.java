/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;

import java.util.Scanner;

public class program4 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int code, oldc, newc, consum, rate;
        String name;
        System.out.println("code:");
        code = input.nextInt();
        input.nextLine();
        System.out.println("name:");
        name = input.nextLine();
        System.out.println("oldc:");
        oldc = input.nextInt();
        System.out.println("newc:");
        newc = input.nextInt();
        consum = newc - oldc;
        if (consum <= 50) {
            rate = consum * 550;
        } else if (consum <= 100) {
            rate = (50 * 550) + ((consum - 50) * 610);
        } else if (consum <= 200) {
            rate = (50 * 550) + (50 * 610) + ((consum - 100) * 720);
        } else
            rate = (50 * 550) + (50 * 610) + (100 * 720) + ((consum - 200) * 830);
        int elc = rate;
        System.out.println("name=" + name + ", code=" + code + ", elc=" + elc);
        input.close();

    }
}
