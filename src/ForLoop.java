import java.util.Scanner;
public class ForLoop {
    public static void main(String[] args) throws InterruptedException{
        // For loop --> used to execute a block of code if condition is true.
        // for loop is used when we know number of iterations.
        // for(initialization; condition; iteration);
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Enter a number: ");
        num = sc.nextInt();
//        for(int i = 1; i <= num; i++){
//            System.out.println(i);
//        }
        for(int i = num; i >= 1; i--){
            System.out.println(i);
            Thread.sleep(1000); // used to wait for a while
        }
        System.out.println("You are done!");
    sc.close();
    }
}
