import java.util.Scanner;
public class PracticeMeth {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String name;
        int age;

        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.print("Enter your age: ");
        age = sc.nextInt();

        happyBirthday(name, age);
        happyBirthday(name, age);
        happyBirthday(name, age);

        sc.close();
    }

    static void happyBirthday(String name, int age) {
        System.out.println("\nHappy Birthday to you " +name);
        System.out.println("Happy Birthday dear " + name +"!");
        System.out.println("You are "+ age +" years old!");
        System.out.println("Happy Birthday to you "+name+"!\n");
    }
}
