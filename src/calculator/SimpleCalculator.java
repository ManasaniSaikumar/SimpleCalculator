package calculator;

import java.util.Scanner;

public class SimpleCalculator 
{

	    // method for addition
	    public static double add(double a, double b) {
	        return a + b;
	    }

	    // method for subtraction
	    public static double subtract(double a, double b) {
	        return a - b;
	    }

	    // method for multiplication
	    public static double multiply(double a, double b) {
	        return a * b;
	    }

	    // method for division
	    public static double divide(double a, double b) {
	        return a / b;  // Note: no check here; if b = 0 you'll get Infinity or runtime issue
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            System.out.print("Enter first number (or type exit): ");
	            String s1 = sc.next();
	            if (s1.equalsIgnoreCase("exit")) {
	                break;
	            }

	            // convert string to double
	            double num1 = Double.parseDouble(s1);

	            System.out.print("Enter operator (+, -, *, /): ");
	            char op = sc.next().charAt(0);

	            System.out.print("Enter second number: ");
	            double num2 = sc.nextDouble();

	            double result = 0;
	            switch (op) {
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
	                    System.out.println("Invalid operator!");
	                    continue;  // go to next iteration
	            }

	            System.out.println("Result: " + result);
	            System.out.println();  // blank line
	        }

	        sc.close();
	        System.out.println("Calculator exiting.");
	    }
	

}
