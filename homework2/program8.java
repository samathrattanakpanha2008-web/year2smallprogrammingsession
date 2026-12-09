/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package homework2;
import java.util.Scanner;
public class program8 {

    public static void main(String args[]) {
        int n,i,j,option,choose,sum,facto=1;
        char a,b;
     Scanner input=new Scanner(System.in);
     System.out.println("choose program1-7");
     System.out.println("1.1+2+3+...+n");
     System.out.println("2.n!");
     System.out.println("3.1!+2!+3!+....+n!");
     System.out.println("4.1+3+5+....+(2n-1)");
     System.out.println("5.2+4+....+2n");
     System.out.println("1*2+2*2+3*2+.....n*2");
     System.out.println("a1+a2+a3+...+an");
     do{
         System.out.println("option:");
         option=input.nextInt();
         switch(option){
             case 1:
                 System.out.println("choose option");
                 System.out.println("1.for loop 2.while loop 3.do/while 4.label");
                 System.out.println("option:");
                 choose=input.nextInt();
                 switch(choose){
                     case 1:
                         for(i=1;i<=n;i++){
                             sum=sum+i;
                         }
                     case 2:
                         while(i<=n){sum=sum+i;i++;}
                     case 3:
                         do{sum=sum+i;i++;}while(i<=n);
                     case 4:
                         i=1; char a;
                         a:
                         sum=sum+i;
                         i++;
                         if(i<=n)
                             goto a;
                         
                 }
             case 2:
                  System.out.println("choose option");
                 System.out.println("1.for loop 2.while loop 3.do/while 4.label");
                 System.out.println("option:");
                 choose=input.nextInt();
                 switch(choose){
                     case 1:
                         for(i=1;i<=n;i++){
                             
                             facto=facto*i;
                         }
                     case 2:
                         
                         while(i<=n){facto=facto*i;i++;}
                     case 3:
                        
                         do{facto=facto*i;i++;}while(i<=n);
                     case 4:
                         i=1; char a;
                         a:
                         facto=facto*i;
                         i++;
                         if(i<=n)
                             goto a;
                         
                 }
             case 3:
                  System.out.println("choose option");
                 System.out.println("1.for loop 2.while loop 3.do/while 4.label");
                 System.out.println("option:");
                 choose=input.nextInt();
                 switch(choose){
                     case 1:
                         for(i=1;i<=n;i++){
                             for(j=1;j<=i;j++){
                             facto=facto*j;
                         }sum=sum+facto;
                     case 2:
                         while(i<=n){facto=1;j=1;}
                         while(j<=i){
                         facto=facto*j;
                         j++;
                         }
                         sum=sum+facto;
                         }
                     case 3:
                         sum=0;
                         i=1;
                         do{facto=1;j=1;
                         do{facto=facto*j;
                         j++;}while(j<=i);
                         sum=sum+facto;
                         i++;
                 }while(i<=n);
                     case 4:
                         sum=0;
                         i=1;
                         a:
                         facto=1;
                         j=1;
                         b:
                         facto=facto*j;
                         j++;
                         if(j<=i)
                             goto b;
                             sum=sum+facto;
                             i++;
                             if(i<=n)
                                 goto a;
                                     
                                     
                             
                         
                 }
             case 4:
                 System.out.println("choose option");
                 System.out.println("1.for loop 2.while loop 3.do/while 4.label");
                 System.out.println("option:");
                 choose=input.nextInt();
                 switch(choose){
                     case 1:
                         for(i=1;i<=n;i++){
                             
                             facto=facto*i;
                         }
                     case 2:
                         
                         while(i<=n){facto=facto*i;i++;}
                     case 3:
                        
                         do{facto=facto*i;i++;}while(i<=n);
                     case 4:
                         i=1; char a;
                         a:
                         facto=facto*i;
                         i++;
                         if(i<=n)
                             goto a;
                         
                 }
                 }
         
     }
    }
}
