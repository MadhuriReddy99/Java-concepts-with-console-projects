import java.util.Scanner;
public class DoWhile {
    public static void main(String[] args) {
        // Do while loop --> it is used to execute a block of code atleast once before checking if a condition is true.

        Scanner sc = new Scanner(System.in);
        int age = 0;
        do{
            System.out.println("Your age can't be negative");
            System.out.print("Enter your age: ");
            age = sc.nextInt();
        }while(age<0);

        System.out.println("You are " + age + " years old.");

        sc.close();
    }


}
