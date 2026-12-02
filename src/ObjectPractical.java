import java.util.Random;
import java.util.Scanner;

public class ObjectPractical {
    public static void main(String[] args) {

        //Object = An entity that holds data (attributes)
        //          and can perform actions (methods)
        //          It is a reference data type

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        Car car = new Car("Ford", "Mustang",2024, "Grey");
        Car car1 = new Car("Swift", "Dizzer", 2025, "Red");

        System.out.println(car.make);
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.price);
        System.out.println(car.isRunning);

        System.out.println(car.isRunning);
        car.start();
        System.out.println(car.isRunning);
        car.stop();
        System.out.println(car.isRunning);
        car.drive();
        System.out.println(car.isRunning);
        car.brake();

        System.out.println(car.make + " " +car1.model);

    }
}
