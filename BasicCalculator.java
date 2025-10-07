//Description: Write a simple Java console application that performs basic arithmetic operations (addition,subtraction, multiplication, division).
// Task 1: Basic Calculator Create a class with methods for each arithmetic operation.
// Take input from the user for numbers and the desired operation.Handle edge cases like division by zero
import java.util.Scanner;
class Calculator{
Scanner sn = new Scanner(System.in);
void addition(){
   System.out.println("Enter 1st number");
   int a = sn.nextInt();
   System.out.println("Enter 2nd number");
   int b = sn.nextInt();
   int c = a + b;
   System.out.println(c);
}
void subtraction(){
   System.out.println("Enter 1st number");
   int a = sn.nextInt();
   System.out.println("Enter 2nd number");
   int b = sn.nextInt();
   int c = a - b;
   System.out.println(c);
}
void multiplication(){
   System.out.println("Enter 1st number");
   int a = sn.nextInt();
   System.out.println("Enter 2nd number");
   int b = sn.nextInt();
   int c = a * b;
   System.out.println(c);
}
void division(){
   System.out.println("Enter 1st number");
   int a = sn.nextInt();
   System.out.println("Enter 2nd number");
   int b = sn.nextInt();
   if(b==0){
   System.out.println("Number cant be divisible by zero ");
   }
   else{
   int c = a / b;
   System.out.println(c);
   }
}
}
public class BasicCalculator{
public static void main(String[] args){
Scanner sn = new Scanner(System.in);
Calculator cal = new Calculator();
int choice;
System.out.println("1. Addition");
System.out.println("2. Subtraction");
System.out.println("3. Multiplication");
System.out.println("4. Division");
System.out.println("Enter your Choice");
choice = sn.nextInt();

switch(choice){
case 1:cal.addition();
       break;
case 2:cal.subtraction();
       break;
case 3:cal.multiplication();
       break;
case 4:cal.division();
       break;
default : System.out.println("Invalid Input");
          break;
}


}
}