public class Abstraction {
    public static void main(String[] args) {

        // abstract = used to define abstract classes and methods.
        // Abstraction is the process of hiding implementation details
        // and showing only functionality or essential features;
        // abstract classes can't be instantiated directly.
        // It can contain both abstract and concrete methods.

        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4, 5);
        Rectangle rectangle = new Rectangle(6, 7);

        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());
    }
}
