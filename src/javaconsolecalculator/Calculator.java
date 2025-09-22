package javaconsolecalculator;

import java.util.Scanner;

public class Calculator {

    public static void addNumbers(Scanner sc) {
        double sum = 0;
        System.out.println("Enter numbers to add type Q to stop");
        for(;;) {
            System.out.print("Number: ");
            if(sc.hasNextDouble()) {
                sum = sum + sc.nextDouble();
            } else {
                String input = sc.next();
                if(input.equalsIgnoreCase("q")) {
                    break;
                }else {
                    System.out.println("Invalid input. Enter a number or 'q; to quit");
                }
            }
        }
        System.out.println("Total sum = " + sum);
    }

    // Subtraction
    public static void subtractNumbers(Scanner sc) {
        System.out.println("Enter first number");
        if(!sc.hasNextDouble()) {
            System.out.println("No valid number entered");
            sc.next();
            return;
        }
        double result = sc.nextDouble();
        System.out.println("Enter numbers to subtract Type 'q' to stop");
        for(;;) {
            System.out.print("Number: ");
            if(sc.hasNextDouble()) {
                result = result - sc.nextDouble();
            } else {
                String input = sc.next();
                if(input.equalsIgnoreCase("q")){
                 break;
                } else {
                    System.out.println("Invalid input Enter a number or 'q' to quit");
                }

            }
        }
        System.out.println("Final Result = " + result);
    }

    // Multiplication
    public static void multiplyNumbers(Scanner sc) {
        double product = 1;
        System.out.println("Enter numbers to multiply type 'q' to exit");
        boolean enterd = false;
        for(;;) {
            System.out.print("Number:- ");
            if(sc.hasNextDouble()) {
                product = product * sc.nextDouble();
                enterd = true;
            }else {
                String input = sc.next();
                if(input.equalsIgnoreCase("q")) {
                    break;
                }else {
                    System.out.println("Invalid input enter a number or 'q' to exit");
                }
            }
        }
        if(enterd) {
            System.out.println("Product = " + product);
        }else {
            System.out.println("No number entered");
        }
    }
    //Division
    public static void divideNumbers(Scanner sc) {
        System.out.println("Enter first number");
        if(!sc.hasNextDouble()) {
            System.out.println("No valid number enterd");
            sc.next();
            return;
        }
        double result = sc.nextDouble();
        System.out.println("Enter numbers to divide by 'type 'q' to exit'");
        for(;;) {
            System.out.print("Number: ");
            if(sc.hasNextDouble()) {
                double divisor = sc.nextDouble();
                if(divisor == 0) {
                    System.out.println("Cant divide by zero");
                    continue;
                }
                result = result / divisor;
            } else {
                String input = sc.next();
                if(input.equalsIgnoreCase("q")) {
                    break;
                }else {
                    System.out.println("Invalid input enter number or 'q' to exit");
                }
            }
        }
        System.out.println("Final result " + result);
    }

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("####### calculator #######");

        for (;;) {
            System.out.println("\n chose option");
            System.out.println("1 Addition");
            System.out.println("2 Subtraction");
            System.out.println("3 Multiplication");
            System.out.println("4 division");
            System.out.println("5 exit");
            System.out.println("Enter your choice 1 to 5");

            int choice;
            if(sc.hasNextInt()) {
                choice = sc.nextInt();
            }else {
                System.out.println("Invalid choice please enter 1-5");
                sc.next();
                continue;
            }
            switch(choice) {
                case 1: addNumbers(sc);
                break;
                case 2: subtractNumbers(sc);
                break;
                case 3: multiplyNumbers(sc);
                break;
                case 4: divideNumbers(sc);
                break;
                case 5:
                    System.out.println("exiting calculator good bye");
                    sc.close();;
                    return;
                default:
                    System.out.println("Invalid choice. please choose 1 to 5");
            }
        }
    }
}
