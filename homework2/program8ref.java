/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;
import java.util.Scanner;

public class program8ref {

    public static void main(String args[]) {

        Scanner input = new Scanner(System.in);

        int choose, loop;
        int n, a = 0;
        int i, j;

        double sum, facto, power;

        System.out.println("===== PROGRAM 8 =====");
        System.out.println("1. 1+2+3+...+n");
        System.out.println("2. n!");
        System.out.println("3. 1!+2!+3!+...+n!");
        System.out.println("4. 1+3+5+...+(2n-1)");
        System.out.println("5. 2+4+6+...+2n");
        System.out.println("6. 1^2+2^2+3^2+...+n^2");
        System.out.println("7. a^1+a^2+a^3+...+a^n");

        System.out.print("Choose problem: ");
        choose = input.nextInt();

        if (choose < 1 || choose > 7) {
            System.out.println("Invalid problem!");
            return;
        }

        System.out.print("Enter n: ");
        n = input.nextInt();

        if (n < 1) {
            System.out.println("Invalid n!");
            return;
        }

        if (choose == 7) {
            System.out.print("Enter a: ");
            a = input.nextInt();
        }

        System.out.println("\n===== LOOP METHOD =====");
        System.out.println("1. For Loop");
        System.out.println("2. While Loop");
        System.out.println("3. Do-While Loop");
        System.out.println("4. Label Loop");

        System.out.print("Choose loop: ");
        loop = input.nextInt();

        sum = 0;
        facto = 1;
        power = 1;
        i = 1;

        switch (loop) {

            // FOR LOOP
            case 1:

                for (i = 1; i <= n; i++) {

                    switch (choose) {

                        case 1:
                            sum = sum + i;
                            break;

                        case 2:
                            facto = facto * i;
                            break;

                        case 3:
                            facto = facto * i;
                            sum = sum + facto;
                            break;

                        case 4:
                            sum = sum + (2 * i - 1);
                            break;

                        case 5:
                            sum = sum + (2 * i);
                            break;

                        case 6:
                            sum = sum + (i * i);
                            break;

                        case 7:
                            power = power * a;
                            sum = sum + power;
                            break;
                    }
                }
                break;

            // WHILE LOOP
            case 2:

                while (i <= n) {

                    switch (choose) {

                        case 1:
                            sum = sum + i;
                            break;

                        case 2:
                            facto = facto * i;
                            break;

                        case 3:
                            facto = facto * i;
                            sum = sum + facto;
                            break;

                        case 4:
                            sum = sum + (2 * i - 1);
                            break;

                        case 5:
                            sum = sum + (2 * i);
                            break;

                        case 6:
                            sum = sum + (i * i);
                            break;

                        case 7:
                            power = power * a;
                            sum = sum + power;
                            break;
                    }

                    i++;
                }
                break;

            // DO-WHILE LOOP
            case 3:

                do {

                    switch (choose) {

                        case 1:
                            sum = sum + i;
                            break;

                        case 2:
                            facto = facto * i;
                            break;

                        case 3:
                            facto = facto * i;
                            sum = sum + facto;
                            break;

                        case 4:
                            sum = sum + (2 * i - 1);
                            break;

                        case 5:
                            sum = sum + (2 * i);
                            break;

                        case 6:
                            sum = sum + (i * i);
                            break;

                        case 7:
                            power = power * a;
                            sum = sum + power;
                            break;
                    }

                    i++;

                } while (i <= n);
                break;

            // LABEL LOOP
            case 4:

                label:
                while (i <= n) {

                    switch (choose) {

                        case 1:
                            sum = sum + i;
                            break;

                        case 2:
                            facto = facto * i;
                            break;

                        case 3:
                            facto = facto * i;
                            sum = sum + facto;
                            break;

                        case 4:
                            sum = sum + (2 * i - 1);
                            break;

                        case 5:
                            sum = sum + (2 * i);
                            break;

                        case 6:
                            sum = sum + (i * i);
                            break;

                        case 7:
                            power = power * a;
                            sum = sum + power;
                            break;
                    }

                    i++;
                }
                break;

            default:
                System.out.println("Invalid loop!");
                return;
        }

        if (choose == 2) {
            System.out.println("Factorial = " + facto);
        } else {
            System.out.println("Result = " + sum);
        }

        input.close();
    }
}

