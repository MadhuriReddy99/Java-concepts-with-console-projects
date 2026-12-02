public class ConstructorInJava {
    public static void main(String[] args) {

        //constructor = A special method to initialize objects.
        //              You can pass arguments to a constructor and setup initial values.

        Student student1 = new Student("Madhuri",21,89.98);
        Student student2 = new Student("Srikanth", 28, 89.00);

        System.out.println(student1.name+" "+student1.age);
        System.out.println(student2.name);
        student1.study();
        student2.study();

        student1.write();
        student2.write();
    }
}
