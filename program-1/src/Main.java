import java.util.Scanner;

class Calculator {

    public double addition(double a, double b){ return a + b; }

    public double subtraction(double a, double b){ return a - b; }

    public double multiplication(double a, double b){ return a * b; }

    public double division(double a, double b){ return a / b; }
}

public class Main {
    public static void main(String[] args) {

        Calculator c = new Calculator();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\nType 'exit' to stop or press Enter to continue...");
            String cmd = sc.nextLine();
            if (cmd.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed.");
                break;
            }

            System.out.println("Enter value 1: ");
            double a = sc.nextDouble();

            System.out.println("Enter value 2: ");
            double b = sc.nextDouble();

            sc.nextLine();

            System.out.println("Enter add / subtract / multiply / divide:");
            String inputOperation = sc.nextLine();

            switch (inputOperation.toLowerCase()) {
                case "add":
                    System.out.println("Result = " + c.addition(a, b));
                    break;
                case "subtract":
                    System.out.println("Result = " + c.subtraction(a, b));
                    break;
                case "multiply":
                    System.out.println("Result = " + c.multiplication(a, b));
                    break;
                case "divide":
                    if (b == 0) {
                        System.out.println("Cannot divide by zero!");
                    } else {
                        System.out.println("Result = " + c.division(a, b));
                    }
                    break;
                default:
                    System.out.println("Invalid operation!");
                    break;
            }
        }

        sc.close();
    }
}
