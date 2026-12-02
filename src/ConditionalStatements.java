import java.util.Scanner;
public class ConditionalStatements {
    public static void main(String[] args) {

//        if statement -> performs a block of code if its condition is true.
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.print("Enter your age: ");
        age = sc.nextInt();


        if (age >= 18 && age <= 39){
            System.out.println("You are an adult!");
        } else if (age >= 40 && age <= 59) {
            System.out.println("You are in middle age!");
        } else if (age >= 60) {
            System.out.println("You are a senior!");
        } else if (age == 0){
            System.out.println("You are a baby!");
        }
        else {
            System.out.println("You are a child!");
        }
    }
}
