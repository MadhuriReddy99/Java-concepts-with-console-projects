import java.util.Scanner;
public class ScannerClass {
    public static void main(String[] args) {
        /*
        SCANNER CLASS is used to take input from users
        For that we need to import a utility package called a scanner
         */
        String name;
        int age;
        String email;
        double gpa;
        boolean isStudent;

        Scanner sc = new Scanner(System.in);

        System.out.print("Are you a student: ");
        isStudent = sc.nextBoolean();
        sc.nextLine();
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        System.out.print("Enter your age: ");
        age = sc.nextInt();

        sc.nextLine(); //common issue --> scanner methods so we need to use this line
        System.out.print("Enter your email address: ");
        email = sc.nextLine();
        System.out.print("Enter your gpa: ");
        gpa = sc.nextDouble();

        System.out.println("\n\nStudent: "+isStudent);
        System.out.println("Hello " +name);

        if (age>=18){
            System.out.println("Your age is "+age+". You're eligible");
        }else{
            System.out.println("You're not eligible");
        }
        System.out.println("Your email is: "+email);
        System.out.println("Your gpa is "+gpa);
        sc.close();
    }
}
