import java.util.Scanner;
public class MathClass {
    public static void main(String[] args) {

        /*
        MATH CLASS ---> we need not to import math class because it is a part of java.lang package.
        It contains static methods, used to perform mathematical calculations.
        methods of math class are =>
        Math.floor(), Math.ceil()
        Math.round()
        Math.abs()
        Math.min(),Math.max()
        Math.sqrt(), Math.cbrt(), Math.pow(a,b);
         */

        //HYPOTENUSE c = Math.sqrt(a^2 + b^2)
        double a, b, c;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of side A: ");
        a = sc.nextDouble();
        System.out.print("Enter the length of side B: ");
        b = sc.nextDouble();
        c = Math.sqrt(Math.pow(a,2) + Math.pow(b,2));

        System.out.printf("Hypotenuse (side C) is: %.2fcm\n" , c);

        sc.close();
    }
}
