public class ToString {
    public static void main(String[] args) {

        // .toString() -> Method inherited from the object class.
        // used to returns a human-readable string representation of an object.
        // By default, It returns a hash code as a unique identifier.
        // It can be overridden to provide meaningful details.

        Car car = new Car("Ford","Mustang",2025,"Red");
        Car car1 = new Car("Swift","Dizzer", 2026,"White");

        System.out.println(car);
        System.out.println(car1);


    }
}
