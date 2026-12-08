/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;

import java.util.Scanner;

public class program5 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int base, hour;
        double total, bonus;
        String name;
        System.out.println("code:");
        input.nextLine();
        System.out.println("name:");
        name = input.nextLine();
        System.out.println("base:");
        base = input.nextInt();
        System.out.println("hour:");
        hour = input.nextInt();
        if (hour <= 160) {
            bonus = 0;
        } else if (hour <= 170) {
            bonus = (hour - 160) * 0.5;
        } else if (hour <= 180) {
            bonus = (10 * 0.5) + ((hour - 170) * 1);
        } else
            bonus = (10 * 0.5) + (10 * 1) + ((hour - 180) * 1.5);

        total = base + bonus;
        System.out.println(name + " total=" + total);
        input.close();
    }
}
