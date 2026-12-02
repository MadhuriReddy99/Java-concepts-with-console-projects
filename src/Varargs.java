public class Varargs {
    public static void main(String[] args) {
        /*
        varargs --> allow a method to accept zero or more arguments of a specified type
       ****** Introduced in JAVA 5 **********
       --> makes methods more flexible, no need for overloaded methods
       --> Java will pack the arguments into an array
       --> it follows syntax ... (ellipsis)
         */
        System.out.println(average(2,4,6,8,10,12));
    }
    static int average(double... numbers){
        double sum = 0;

        if(numbers.length == 0){
            return 0;
        }

        for(double num : numbers) {
            sum += num;

        }
        return (int) (sum / numbers.length);
    }

}
