public class Student {

    String name;
    int age;
    double gpa;
    Student(String name, int age, double gpa){
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
    void study(){
        System.out.println(name + " is studying.");
    }
    void write(){
        System.out.println(name + " is writing.");
    }
}
