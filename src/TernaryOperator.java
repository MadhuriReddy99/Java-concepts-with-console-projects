import java.util.Scanner;
public class TernaryOperator {
    public static void main(String[] args) {
        // Ternary operator (? :)-> It is a shortcut form of if-else statement
        // Here it can return one of two values based on condition.
        // variable = (condition) ? ifTrue : ifFalse; ---> values must be in double quotes

        Scanner sc = new Scanner(System.in);
        int num1;
        int score;
        int hours;

        System.out.print("Enter time: ");
        hours = sc.nextInt();
        String timeOfDay = (hours < 12) ? "A.M." : "P.M.";
        System.out.println(timeOfDay);

        System.out.print("Enter a number: ");
        num1 = sc.nextInt();
        String evenOrOdd = (num1 % 2 == 0) ? "Even" : "Odd";
        System.out.println("Given number is " + evenOrOdd);

        System.out.print("Enter your score: ");
        score = sc.nextInt();
        String passOrFail = (score>=70) ? "PASS" : "FAIL";
        System.out.println("You are " + passOrFail +"!");


    }
}
