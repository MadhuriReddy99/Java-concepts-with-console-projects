public class MethodOverriding {
    public static void main(String[] args) {

        // Method overriding = When a subclass provides its own
        //                     implementation of a method that is already defined.
        //                      Allows for code reusability and give specific implementations.

        Dog1 dog = new Dog1();
        Cat1 cat = new Cat1();

        dog.move();
        dog.makesSound();

        cat.move();
        cat.makesSound();

    }
}
