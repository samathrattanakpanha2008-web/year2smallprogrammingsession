/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;
import java.util.Scanner;
public class newpro8 {
    public static void main(String args[]) {
        try (Scanner input = new Scanner(System.in)) {
            int i,j,n,a,option,choose,fact;
            double sum;
            System.out.println("choose 1 programm");
            System.out.println("1.1+2+3+....+n");
            System.out.println("n!");
            System.out.println("3.1!+2!+3!+.....+n!");
            System.out.println("4.1+2+5+....+(2n-1)");
                    
            System.out.println("5.2+4+....+2n");
            System.out.println("1*1+2*2+3*3+....+n*n");
            System.out.println("7.a1+a2+a3+.....+an");
            System.out.println("choose 1 program to calculate");
            option=input.nextInt();
            System.out.println("choose loop:1.for loop 2.while loop 3.do while 4.label:");
            choose=input.nextInt();
            switch(choose){
                case 1 -> {
                    System.out.println("for loop");
                    switch(option){
                        case 1 -> {
                            System.out.println("N:");
                            n=input.nextInt();
                            sum = 0;
                            for ( i = 1; i <= n; i++) {
                                sum += i;
                            }
                            System.out.println(sum);
                        }
                        case 2 -> {
                            System.out.println("N:");
                            n=input.nextInt();
                            fact = 1;
                            for ( i = 1; i <= n; i++) {
                                fact *= i;
                            }System.out.println(fact);
                        }
                        case 3 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            for (i = 1; i <= n; i++) {
                                fact = 1;
                                
                                for (j = 1; j <= i; j++) {
                                    fact *= j;
                                }
                                
                                sum += fact;
                            }
                            
                            System.out.println(sum);
                        }
                        case 4 -> {
                            System.out.println("N:");
                            n=input.nextInt();
                            sum = 0;
                            for ( i = 1; i <= n; i++) {
                                sum += (2 * i - 1);
                            }
                            System.out.println(sum);
                        }
                        case 5 -> {
                            System.out.println("N:");
                            n=input.nextInt();
                            sum = 0;
                            for ( i = 1; i <= n; i++) {
                                sum += (2 * i);
                            }
                            System.out.println(sum);
                        }
                        case 6 -> {
                            System.out.println("N;");
                            n=input.nextInt();
                            sum = 0;
                            for ( i = 1; i <= n; i++) {
                                sum += (i * i);
                            }
                            System.out.println(sum);
                        }
                        case 7 -> {
                            System.out.println("Enter N:");
                            n = input.nextInt();
                            System.out.println("Enter a:");
                            a = input.nextInt();
                            sum = 0;
                            for (i = 0; i < n; i++) {
                                sum += Math.pow(a, i);
                            }
                            
                            System.out.println("Sum = " + sum);
                        }
                    }
                }
                case 2 -> {
                    System.out.println("while loop");
                    switch(option){
                        case 1 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            while (i <= n) {
                                sum += i;
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 2 ->       {
                            System.out.println("N:");
                            n = input.nextInt();
                            fact = 1;
                            i = 1;
                            while (i <= n) {
                                fact *= i;
                                i++;
                            }
                            System.out.println(fact);
                        }
                        
                        case 3 ->       {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            while (i <= n) {
                                fact = 1;
                                j = 1;
                                while (j <= i) {
                                    fact *= j;
                                    j++;
                                }
                                sum += fact;
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 4 ->       {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            while (i <= n) {
                                sum += (2 * i - 1);
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 5 ->       {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            while (i <= n) {
                                sum += (2 * i);
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 6 ->       {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            while (i <= n) {
                                sum += (i * i);
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 7 ->       {
                            System.out.println("Enter N:");
                            n = input.nextInt();
                            System.out.println("Enter a:");
                            a = input.nextInt();
                            sum = 0;
                            i = 0;
                            while (i < n) {
                                sum += Math.pow(a, i);
                                i++;
                            }
                            System.out.println("Sum = " + sum);
                        }
                        
                        
                    }
                }case 3 -> {
                    System.out.println("do while loop");
                    switch(option){
                        case 1 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            do {
                                sum += i;
                                i++;
                            } while (i <= n);
                            System.out.println(sum);
                        }
                        
                        case 2 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            fact = 1;
                            i = 1;
                            do {
                                fact *= i;
                                i++;
                            } while (i <= n);
                            System.out.println(fact);
                        }
                        
                        case 3 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            do {
                                fact = 1;
                                j = 1;
                                do {
                                    fact *= j;
                                    j++;
                                } while (j <= i);
                                sum += fact;
                                i++;
                            } while (i <= n);
                            System.out.println(sum);
                        }
                        
                        case 4 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            do {
                                sum += (2 * i - 1);
                                i++;
                            } while (i <= n);
                            System.out.println(sum);
                        }
                        
                        case 5 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            do {
                                sum += (2 * i);
                                i++;
                            } while (i <= n);
                            System.out.println(sum);
                        }
                        
                        case 6 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            do {
                                sum += (i * i);
                                i++;
                            } while (i <= n);
                            System.out.println(sum);
                        }
                        
                        case 7 -> {
                            System.out.println("Enter N:");
                            n = input.nextInt();
                            System.out.println("Enter a:");
                            a = input.nextInt();
                            sum = 0;
                            i = 0;
                            do {
                                sum += Math.pow(a, i);
                                i++;
                            } while (i < n);
                            System.out.println("Sum = " + sum);
                        }
                    }
                }case 4 -> {
                    System.out.println("label loop");
                    switch(option){
                        case 1 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            loop1:
                            while (i <= n) {
                                sum += i;
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 2 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            fact = 1;
                            i = 1;
                            loop2:
                            while (i <= n) {
                                fact *= i;
                                i++;
                            }
                            System.out.println(fact);
                        }
                        
                        case 3 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            loop3:
                            while (i <= n) {
                                fact = 1;
                                j = 1;
                                loop4:
                                while (j <= i) {
                                    fact *= j;
                                    j++;
                                }
                                sum += fact;
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 4 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            loop5:
                            while (i <= n) {
                                sum += (2 * i - 1);
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 5 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            loop6:
                            while (i <= n) {
                                sum += (2 * i);
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 6 -> {
                            System.out.println("N:");
                            n = input.nextInt();
                            sum = 0;
                            i = 1;
                            loop7:
                            while (i <= n) {
                                sum += (i * i);
                                i++;
                            }
                            System.out.println(sum);
                        }
                        
                        case 7 -> {
                            System.out.println("Enter N:");
                            n = input.nextInt();
                            System.out.println("Enter a:");
                            a = input.nextInt();
                            sum = 0;
                            i = 0;
                            loop8:
                            while (i < n) {
                                sum += Math.pow(a, i);
                                i++;
                            }
                            System.out.println("Sum = " + sum);
                        }
                    }
                }
                
                
                
                
            }
        }
            }
        }
        
    

