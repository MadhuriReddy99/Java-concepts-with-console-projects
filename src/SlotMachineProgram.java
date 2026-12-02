import java.util.Scanner;
import java.util.Random;
public class SlotMachineProgram {
    public static void main(String[] args) {
        // JAVA SLOT MACHINE PROGRAM
        Scanner sc = new Scanner(System.in);

        String[] symbols = {"🍒","🍉","🍋","🔔","⭐"};
        int balance = 100;
        double bet;
        int payout;
        String[] row;

        System.out.println("***************************");
        System.out.println("Welcome to Java Slots");
        System.out.print("Symbols: ");
        for(String symbol : symbols){
            System.out.print(symbol + " ");
        }
        System.out.println("\n***************************");
        while(balance > 0){
           System.out.println("Current balance: $" + balance);
           System.out.print("Place your bet amount: ");
           bet = sc.nextInt();

           if(bet > balance){
               System.out.println("INSUFFICIENT FUNDS");
               continue;
           } else if (bet <= 0) {
               System.out.println("Bet must be greater than 0");
           }else {
               balance -= bet;
           }
            System.out.println("Spinning...");
            row = spinRow();
            printRow(row);
            payout = getPayout(row, (int) bet);
            if(payout > 0){
                System.out.println("You won $" + payout);
                balance += payout;
            }else {
                System.out.println("Sorry you loost this round");
            }
        }
    sc.close();
    }
    static String[] spinRow(){
        String[] symbols = {"🍒","🍉","🍋","🔔","⭐"};
        String[] row = new String[3];
        Random random = new Random();
        for(int i = 0; i < 3; i++){
            row[i] = symbols[random.nextInt(symbols.length)];
        }

        System.out.println(row[0] + row[1] + row[2]);
        return row;
    }
    static void printRow(String[] row) {
        System.out.println("***************************");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("***************************");
    }
    static int getPayout(String[] row, int bet){
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 10;
                case "⭐" -> bet * 20;
                default -> 0;
            };
        }
        return 0;
    }
}
