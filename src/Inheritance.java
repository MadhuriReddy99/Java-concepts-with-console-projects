public class Inheritance {
    public static void main(String[] args) {

        // Inheritance = One class inherits the attribute and methods from another class.
        // Child <- Parent <- GrandParent
        Animal animal = new Animal();
        Dog dog = new Dog();
        Cat cat = new Cat();
        Plant plant = new Plant();

//        System.out.println(animal.isAlive);
//        System.out.println(dog.lives);
//        System.out.println(cat.lives);
        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);
        System.out.println(plant.isAlive);

//        animal.eat();
//        animal.sleep();
        dog.speak();
        cat.speak();
        plant.photosynthesis();
    }
}

