package calculator_program;

import java.util.Scanner;

public class calculator {


    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }

    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }

    public static double divide(double num1, double num2) {
     
        if (num2 == 0) {
            System.out.println("Error: Cannot divide by zero.");
            
            return Double; 
        }
        return num1 / num2;
    }
  
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        String choice; 

       
        do {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            
            char operator = scanner.next().charAt(0); 

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result = 0; 
            boolean validOperator = true; 
       
            switch (operator) {
                case '+':
                    result = add(num1, num2);
                    break;
                case '-':
                    result = subtract(num1, num2);
                    break;
                case '*':
                    result = multiply(num1, num2);
                    break;
                case '/':
                    result = divide(num1, num2);
                    break;
                default:
             
                    System.out.println("Error: Invalid operator.");
                    validOperator = false;
            }

            
            if (validOperator && !Double.isNaN(result)) {
                
                System.out.println(num1 + " " + operator + " " + num2 + " = " + result);
            }      
            System.out.print("Do you want to perform another calculation? (yes/no): ");
            choice = scanner.next();

        } while (choice.equalsIgnoreCase("yes")); 

        System.out.println("Calculator shutting down. Goodbye!");
        scanner.close();
    }
}