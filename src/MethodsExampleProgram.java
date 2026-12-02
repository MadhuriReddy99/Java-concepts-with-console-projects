import java.util.Scanner;
public class MethodsExampleProgram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double num;
//        String firstName;
//        String lastName;

        System.out.print("Enter the number: ");
        num = sc.nextDouble();

        System.out.println(square(num));
        System.out.println(square(num));
        System.out.println(cube(num));
        System.out.println(squareRoot(num));
        System.out.println(getFullName("Avanaganti", "Madhuri"));
        System.out.println(21);
    }
    static double square(double num){
        return num * num;
    }
    static double cube(double num){
        return num * num * num;
    }
    static double squareRoot(double num){
        return Math.sqrt(num);
    }
    static String getFullName(String firstName, String lastName){
        return firstName + " " + lastName;
    }
    static boolean ageCheck(int age){
        if(age>=18){
            return true;
        }else{
            return false;
        }
    }
}
