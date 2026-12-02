import java.sql.SQLOutput;
import java.util.Scanner;
public class WeightConversionProgram {
    public static void main(String[] args) {
        // WEIGHT CONVERSION PROGRAM
        Scanner sc = new Scanner(System.in);
        int choice;
        double weight;
        double newWeight;
        System.out.println("Weight Conversion Program");
        System.out.println("1: Convert grams to kgs");
        System.out.println("2: Convert kgs to grams");

        System.out.print("Choose an option: ");
        choice = sc.nextInt();

        if(choice == 1){
            System.out.print("Enter the weight in grams: ");
            weight = sc.nextDouble();
            newWeight = weight / 1000;
            System.out.printf("The new weight in kgs is: %.2f", newWeight);
        }else if(choice == 2){
            System.out.print("Enter the weight in kgs: ");
            weight = sc.nextDouble();
            newWeight = weight * 1000;
            System.out.printf("The new weight in grams is: %.2f", newWeight);
        }else{
            System.out.println("Invalid Choice!");
        }


    }
}
