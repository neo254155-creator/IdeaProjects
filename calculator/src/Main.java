import java.util.Scanner;

 class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Calculator!");

        while (true) {
            System.out.println("Choose an operation: +, -, *, / or type 'exit' to quit");
            String operation = scanner.next();

            if (operation.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the calculator. Goodbye!");
                break;
            }

            System.out.println("Enter the first number:");
            double num1 = scanner.nextDouble();

            System.out.println("Enter the second number:");
            double num2 = scanner.nextDouble();

            double result;

            switch (operation) {
                case "+":
                    result = num1 + num2;
                    System.out.println("The result is: " + result);
                    break;
                case "-":
                    result = num1 - num2;
                    System.out.println("The result is: " + result);
                    break;
                case "*":
                    result = num1 * num2;
                    System.out.println("The result is: " + result);
                    break;
                case "/":
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("The result is: " + result);
                    } else {
                        System.out.println("Error: Division by zero is not allowed.");
                    }
                    break;
                default:
                    System.out.println("Invalid operation. Please try again.");
            }
        }

        scanner.close();
    }
}