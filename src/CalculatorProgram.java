import java.util.Scanner;
public class CalculatorProgram {
    public static void main(String[] args) {
        // Calculator Program
        Scanner sc = new Scanner(System.in);

        double num1;
        double num2;
        char operator;

        System.out.print("Enter the first number: ");
        num1 = sc.nextDouble();

        System.out.print("Enter an operator (+, -, *, /, ^): ");
        operator = sc.next().charAt(0);

        System.out.print("Enter the second number: ");
        num2 = sc.nextDouble();

        switch (operator){
            case '+' -> System.out.println(num1 + num2);
            case '-' -> System.out.println(num1 - num2);
            case '*' -> System.out.println(num1 * num2);
            case '/' -> {
                if(num2 == 0){
                    System.out.println("Cannot divisible by zero");
                }else{
                    System.out.println(num1 / num2);
                }
            }
            case '^' -> System.out.println(Math.pow(num1, num2));
            default -> System.out.println(operator + "is invalid!");
        }

        sc.close();
    }
}
