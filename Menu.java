import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public float add(float a, float b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public float subtract(float a, float b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public float multiply(float a, float b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return a / b;
    }

    public float divide(float a, float b) {
        if (b == 0.0f) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0.0f;
        }
        return a / b;
    }
}

public class Menu {
    public static void main(String[] args) throws IOException {
		System.out.println("NAME: TEESHA KRIPLANI");
		System.out.println("ROLL NO.: 2503089 ");
		System.out.println("BATCH: C21");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Calculator calc = new Calculator();

        System.out.println("--- INTEGER OPERATIONS ---");
        System.out.print("Enter first integer: ");
        int int1 = Integer.parseInt(reader.readLine().trim());
        System.out.print("Enter second integer: ");
        int int2 = Integer.parseInt(reader.readLine().trim());

        System.out.println("Addition: " + calc.add(int1, int2));
        System.out.println("Subtraction: " + calc.subtract(int1, int2));
        System.out.println("Multiplication: " + calc.multiply(int1, int2));
        System.out.println("Division: " + calc.divide(int1, int2));

        System.out.println("\n--- FLOAT OPERATIONS ---");
        System.out.print("Enter first float value: ");
        float float1 = Float.parseFloat(reader.readLine().trim());
        System.out.print("Enter second float value: ");
        float float2 = Float.parseFloat(reader.readLine().trim());

        System.out.println("Addition: " + calc.add(float1, float2));
        System.out.println("Subtraction: " + calc.subtract(float1, float2));
        System.out.println("Multiplication: " + calc.multiply(float1, float2));
        System.out.println("Division: " + calc.divide(float1, float2));
    }
}