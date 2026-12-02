import java.util.Scanner;
public class NestedIfStatements {
    public static void main(String[] args) {

        // Nested If statements are if statement inside another if statement
        Scanner sc = new Scanner(System.in);
        String name;
        int age;
        boolean isStudent;
        String course = "Python course";

        System.out.print("Enter your name: ");
        name = sc.nextLine();
        System.out.print("Enter your age: ");
        age = sc.nextInt();
        System.out.print("Are you a student? ");
        isStudent = sc.nextBoolean();

        if(age >= 18){
            if(isStudent){
                System.out.printf("\n%s, You are eligible for %s!\n", name, course);
            }else{
                System.out.printf("%s, You are not eligible for %s!\n", name, course);
            }
        }else {
            System.out.printf("%s, even though you are student. your age is %d, so you are not allowed!\n", name, age);
        }

        sc.close();
    }
}
