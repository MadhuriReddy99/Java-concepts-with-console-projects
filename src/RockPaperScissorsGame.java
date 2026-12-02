import java.util.Locale;
import java.util.Random;
import java.util.Scanner;
public class RockPaperScissorsGame {
    public static void main(String[] args) {
        // Rocker Paper Scissors Game
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissor"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";
        do{
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = sc.nextLine().toLowerCase(Locale.ROOT);

            if(!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")){
                System.out.println("Invalid choice");
                continue;
            }
            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer choice: " + computerChoice);

            if(playerChoice.equals(computerChoice)) {
                System.out.println("It's a tie!");
            }else if (playerChoice.equals("rock") && computerChoice.equals("scissors")) {
                System.out.println("You win!");
            }else if (playerChoice.equals("paper") && computerChoice.equals("rock")) {
                System.out.println("You win!");
            }else if (playerChoice.equals("scissors") && computerChoice.equals("paper")) {
                System.out.println("You win!");
            }else{
                System.out.println("You lose!");
            }
            System.out.print("PLay again (yes/no): ");
            playAgain = sc.nextLine().toLowerCase(Locale.ROOT);
        }while(playAgain.equals("yes"));
        System.out.println("Thanks for playing!");
        sc.close();
    }
}
