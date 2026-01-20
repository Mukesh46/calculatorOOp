
class CalculatorUtils {

    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }


    static int subtract(int a, int b) {
        return a - b;
    }


    static int multiply(int a, int b) {
        return a * b;
    }


    static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }


    static void displayResult(String operation, int result) {
        System.out.println(operation + " Result: " + result);
    }


    static void changeValue(int x) {
        x = 100; // This change will not affect original variable
        System.out.println("Inside method, value = " + x);
    }
}


public class Main {
    public static void main(String[] args) {

        // Independent method testing
        int a = 10, b = 5;

        CalculatorUtils.displayResult("Addition", CalculatorUtils.add(a, b));
        CalculatorUtils.displayResult("Subtraction", CalculatorUtils.subtract(a, b));
        CalculatorUtils.displayResult("Multiplication", CalculatorUtils.multiply(a, b));

        // Exception handling test
        try {
            CalculatorUtils.displayResult("Division", CalculatorUtils.divide(a, 0));
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Method overloading test
        double result = CalculatorUtils.add(10.5, 20.3);
        System.out.println("Addition (double) Result: " + result);

        // Pass-by-value demonstration
        int value = 50;
        System.out.println("Before method call, value = " + value);
        CalculatorUtils.changeValue(value);
        System.out.println("After method call, value = " + value);
    }
}
