import java.util.Scanner;
public class AreaOfCircle {
    public static void main(String[] args) {

        /*
          circumference = 2 * pi * r
          area of circle = 2 * pi * r^2
          volume = (4.0 / 3.0) * pi * r^3

         */

        Scanner sc = new Scanner(System.in);
        int radius;
        System.out.print("Enter the radius: ");
        radius = sc.nextInt();

        double circumference = 2 * Math.PI * radius;
        double area = 2 * Math.PI * Math.pow(radius, 2);
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);

        System.out.printf("The circumference of circle is: %.1fcm\n" , circumference);
        System.out.printf("The area of circle is: %.1fcm\n" , area);
        System.out.printf("The volume of circle is: %.1fcm\n" , volume);

        sc.close();
    }
}
