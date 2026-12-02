import java.util.Scanner;
public class LogicalOperators {
    public static void main(String[] args) {
        // Logical Operators (&&, || ,!)--> used to check the condition.
        // && --> checks the condition if both condition must be true.
        // || --> one of two condition, one must be true.
        // ! --> condition not must be true.

        Scanner sc = new Scanner(System.in);
        // userName must be between 4-12 characters
        // userName must not contain spaces or underscores
        String userName;
        System.out.print("Enter your name: ");
        userName = sc.nextLine();
        if(userName.length() < 4 || userName.length()>12){
            System.out.println("Username must be between 4-12 characters");
        }else if(userName.contains(" ") || userName.contains("_")){
            System.out.println("Username must not contain spaces or underscores");
        }else{
            System.out.println("Welcome "+ userName);
        }
//        double temp;
//        boolean isSunny = false;
//
//        System.out.print("Enter the temperature: ");
//        temp = sc.nextDouble();
//
//        if(temp <= 30 && temp >=0 && isSunny) {
//            System.out.println("The weather is Good!");
//            System.out.println("It is sunny outside");
//        } else if (temp <= 30 && temp >=0 && !isSunny) {
//            System.out.println("The weather is Good!!");
//            System.out.println("It is CLOUDY outside");
//        } else if(temp > 30 || temp < 0){
//            System.out.println("The weather is Bad!!");
//        }
    sc.close();
    }
}
