public class SuperKeyword {
    public static void main(String[] args) {

        //Super = refers to the parent class
        // --> used in constructors and method overriding
        // --> Calls the parent constructor to initialize attributes.

        Person person = new Person("Avanaganti", "Madhuri");
        Student1 student = new Student1("Avanaganti","madhuri", 8.98);
        Employee employee = new Employee("pagila","srikanth",50000);
//        System.out.println(person.firstName);
//        System.out.println(person.lastName);
//        System.out.println(student.gpa);
//        System.out.println(student.firstName);
        person.showName();
        student.showGPA();
        employee.showSalary();

    }
}
