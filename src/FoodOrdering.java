import java.util.Scanner;
public class FoodOrdering {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String[] foods;
        int size;

        System.out.print("Enter # of food do you want?:");
        size = sc.nextInt();

        foods = new String[size];

        sc.nextLine();
        for(int num = 0 ; num < size; num++){
            System.out.print("Enter a food: ");
            foods[num] = sc.nextLine();
        }

        for(String food : foods){
            System.out.println(food);
        }
        sc.close();
    }
}
