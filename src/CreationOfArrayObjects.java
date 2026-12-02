public class CreationOfArrayObjects {
    public static void main(String[] args) {
        Car1 car =  new Car1("Mustang","grey");
        Car1 car1 = new Car1("Corvette","Red");
        Car1 car2 = new Car1("Charger", "Blue");

        Car1[] cars = {car, car1, car2};

        for(int i = 0; i <  cars.length; i++){
            cars[i].drive();
        }

    }
}
