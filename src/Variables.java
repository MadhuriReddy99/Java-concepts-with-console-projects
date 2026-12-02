public class Variables {
    public static void main(String[] args) {
        // VARIABLE --> is a containter which stores a value
        /*
            PRIMITIVE = simple value stored directly in memory (stack)
            REFERENCE = memory address (stack) that points to the (heap)

            primitive --> int, float, short, long, double, byte, char, boolean
            reference --> object, string, array

            2 steps to create a variable
                1. declaration
                2. assignment
         */
        int age; //declaration
        age = 21; // assignment
        // double
        double price = 19.99;
        double gpa = 3.5;
        double temperature =-12.5;
        //char
        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        // boolean
        boolean isStudent = true;// isStudent is a camelCase (naming convension)
        boolean forSale = false;
        boolean isOnline = true;

        if (!isStudent) {
            System.out.println("He is a student");
        }else{
            System.out.println("Not a student!");
        }

        // Reference type ---> String can be written in ' ' or " " quotes
        String name = "madhuri reddy";
        String food = "pizza";
        String email = "madhurireddy@gmail.com";

        System.out.println(age);

        System.out.println("$" +price);
        System.out.println(gpa);
        System.out.println(temperature + "°C");

        System.out.println(grade);
        System.out.println(symbol);
        System.out.println(currency);

        System.out.println(isStudent);
        System.out.println(forSale);
        System.out.println(isOnline);

        System.out.println("Hello " + name + ", Welcome to Java practice session!");
        System.out.println("Your favourite food item is: " + food);
        System.out.println("Please enter your Email Id: "+email);
    }
}
