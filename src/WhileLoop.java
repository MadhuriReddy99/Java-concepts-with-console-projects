import java.util.Scanner;
public class WhileLoop {
    public static void main(String[] args) {
        // While Loop --> repeat some code forever
        // while some condition remains true
        Scanner sc = new Scanner(System.in);
        String name = "";
        int age;

        System.out.print("Enter your age: ");
        age = sc.nextInt();

        while(age < 0) {
            System.out.println("Your age can't be negative");
            System.out.print("Enter your age: ");
            age = sc.nextInt();
        }
        System.out.println("You are " + age + " years old");

        sc.nextLine();
        while(name.isEmpty()){
            System.out.print("Enter your name: ");
            name = sc.nextLine();
        }
        System.out.println("Hello " +name);

        sc.close();
    }
}
