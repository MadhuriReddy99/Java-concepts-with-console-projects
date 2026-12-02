import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        // Number Guessing Game

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int guess;
        int attempts = 0;
        int min = 1;
        int max = 10;
        int randomNumber = random.nextInt(1,101);
        System.out.println("Number Guessing Game");
        System.out.println("Guess a number between 1-100");
        System.out.print("Enter a guess: ");
        guess = sc.nextInt();
        do{
            System.out.print("Enter a guess: ");
            guess = sc.nextInt();
            attempts++;
            if(guess < randomNumber){
                System.out.println("TOO LOW! Try again");
            }else if(guess > randomNumber){
                System.out.println("TOO HIGH! Try again");
            }else{
                System.out.println("You have won!");
                System.out.printf("%d of attempts" ,attempts);
            }

        }while(guess != randomNumber);


        sc.close();
    }
}
