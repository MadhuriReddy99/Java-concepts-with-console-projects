public class Student1 extends Person{

    double gpa;

    Student1(String firstName, String lastName, double gpa){
        super(firstName, lastName);
        this.gpa = gpa;
    }
    void showGPA(){
        System.out.println(lastName + " 's gpa is: " + this.gpa);
    }
}
