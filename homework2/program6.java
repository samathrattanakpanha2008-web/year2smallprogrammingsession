/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;

import java.util.Scanner;

public class program6 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int quan;
        float price, amount, discount;
        String name;
        System.out.println("code:");
        input.nextLine();
        System.out.println("name");
        name = input.nextLine();
        System.out.println("quan:");
        quan = input.nextInt();
        System.out.println("price:");
        price = input.nextInt();
        amount = quan * price;
        if (amount <= 300) {
            discount = 0;
        } else if (amount <= 500) {
            discount = (amount - 300) * 5 / 100;
        } else if (amount <= 1000) {
            discount = (500 - 300) * 5 / 100 + (amount - 500) * 10 / 100;
        } else
            discount = (500 - 300) * 5 / 100 + (1000 - 500) * 10 / 100 + (amount - 1000) * 15 / 100;

        float total = amount - discount;
        System.out.println("name:" + name);
        System.out.println("amount:" + amount);
        System.out.println("total=" + total);
        input.close();

    }
}
