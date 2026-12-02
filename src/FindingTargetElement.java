import java.util.Scanner;
public class FindingTargetElement {
    public static void main(String[] args) {
        // Finding a target element using an array

        Scanner sc = new Scanner(System.in);
        int[] numbers = {1,9,2,8,3,5,4};
        String[] fruits = {"apple", "banana", "mango"};
        boolean isFound = false;
        String target;

        System.out.print("Enter a fruit to search for: ");
        target = sc.nextLine();
        for(int i = 0; i < fruits.length; i++){
            if(fruits[i].equals(target)) {
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }
        if(!isFound){
            System.out.println("Element not found in the array");
        }
    }
}
