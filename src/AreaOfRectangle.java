import java.util.Scanner;
public class AreaOfRectangle {
    public static void main(String[] args) {

        /*
        Calculate the area of a rectangle
            FORMULA: area = height * width
         */

        double height, width, area;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height of the rectangle: ");
        height = sc.nextInt();
        System.out.print("Enter width of the rectangle: ");
        width = sc.nextInt();

        area = height * width;
        System.out.println("Area of the rectangle is "+area+"cm");

    }
}
