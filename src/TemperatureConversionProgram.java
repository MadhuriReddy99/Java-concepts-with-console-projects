import java.util.Scanner;
public class TemperatureConversionProgram {
    public static void main(String[] args) {
        // TEMPERATURE CONVERSION PROGRAM
        Scanner sc = new Scanner(System.in);
        double temp;
        double newTemp;
        String unit;

        System.out.print("Enter the temperature: ");
        temp = sc.nextDouble();

        sc.nextLine();
        System.out.print("Convert to Celsius or Fahrenheit? (C or F): ");
        unit = sc.nextLine().toUpperCase();

        newTemp = (unit.equals("C")) ? (temp * 5 / 9) - 32 : (temp * 5 / 9) + 32;

        System.out.printf("%.1f°%s", newTemp, unit);

        sc.close();
    }

}
