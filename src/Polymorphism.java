public class Polymorphism {
    public static void main(String[] args) {

        // Polymorphism = "POLY" = "MANY", "MORPH" = "SHAPE"
        // Objects can identify as other objects.
        // Objects can be treated as objects of a common superclass.

        Car2 car2 = new Car2();
        Bike bike = new Bike();
        Boot boot = new Boot();

        Vehicle[] vehicles = {car2, bike, boot};

        for(Vehicle vehicle : vehicles){
            vehicle.go();
        }

//        car2.go();
//        bike.go();
//        boot.go();
    }
}
