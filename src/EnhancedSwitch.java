import java.util.Locale;
import java.util.Scanner;
public class EnhancedSwitch {
    public static void main(String[] args) {
        // Enhanced Switch --> It is a replacement of many else if statements
        // It is a Java14 feature

        Scanner sc = new Scanner(System.in);
        String day;
        System.out.print("Enter the day of a week: ");
        day = sc.nextLine().toLowerCase(Locale.ROOT);

        switch (day) {
            case "monday","tuesday","wednesday","thursday","friday" -> System.out.println("It is a weekday 😒");
//            case "tuesday" -> System.out.println("It is a weekday 😒");
//            case "wednesday" -> System.out.println("It is a weekday 😒");
//            case "thursday" -> System.out.println("It is a weekday 😒");
//            case "friday" -> System.out.println("It is a weekday 😒");
            case "saturday" -> System.out.println("It is the weekend 😊");
            case "sunday" -> System.out.println("It is a holiday 😍");
            default -> System.out.println(day + " is not a day");
        }
    }
}
