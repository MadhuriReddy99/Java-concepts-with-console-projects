import java.util.Scanner;
public class MadLibsGame {
    public static void main(String[] args) {
        // MadLibs Game
        Scanner sc = new Scanner(System.in);
        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;
        System.out.print("Enter adjective1: ");
        adjective1 = sc.nextLine();
        System.out.print("Enter noun1: ");
        noun1 = sc.nextLine();
        System.out.print("Enter adjective2: ");
        adjective2 = sc.nextLine();
        System.out.print("Enter verb1: ");
        verb1 = sc.nextLine();
        System.out.print("Enter adjective3: ");
        adjective3 = sc.nextLine();
        System.out.println("\n\nToday I went to a " + adjective1 + " zoo.");
        System.out.println("In an exhibit, I saw a " + noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
        System.out.println("I was " + adjective3 + "!");

        sc.close();
    }
}
