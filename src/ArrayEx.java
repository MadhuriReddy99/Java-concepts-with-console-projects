import java.util.Arrays;
public class ArrayEx {
    public static void main(String[] args) {
        // Array -> a collection of values of the same data type
        //  * think of it as a variable that can store more than 1 value *
//        String fruit = "apple";
//        System.out.println(fruit);
        String[] fruits = {"apple","orange","banana","pineapple"};
        fruits[3] = "mango";
        int numOfFruits = fruits.length;
        System.out.println(numOfFruits);
        Arrays.sort(fruits);
//        Arrays.fill(fruits, "pineapples");

//        for(int i = 0; i < fruits.length; i++ ){
//            System.out.println(fruits[0]);
//        }
        // Enhanced for loop
        for(String fruit : fruits ){
            System.out.println(fruit);
        }


    }
}
