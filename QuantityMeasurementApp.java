import java.util.Scanner;

public class QuantityMeasurementApp {

    // Method to check equality of two feet values
    public boolean areFeetEqual(double value1, double value2) {
        return value1 == value2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuantityMeasurementApp app = new QuantityMeasurementApp();

        // Taking user input
        System.out.print("Enter first value in feet: ");
        double feet1 = scanner.nextDouble();

        System.out.print("Enter second value in feet: ");
        double feet2 = scanner.nextDouble();

        // Comparing values
        boolean result = app.areFeetEqual(feet1, feet2);

        // Display result
        if (result) {
            System.out.println("Both measurements are equal.");
        } else {
            System.out.println("Measurements are not equal.");
        }

        scanner.close();
    }
}
