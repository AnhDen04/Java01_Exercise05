import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your weight in kilograms: ");
        double weight = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter your height in meters: ");
        double height = Double.parseDouble(scanner.nextLine());

        double bmi = weight / (height * height);

        System.out.printf("Your BMI is: %.2f\n", bmi);

        scanner.close();
    }
}
