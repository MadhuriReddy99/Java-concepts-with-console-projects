import java.util.Scanner;
public class BreakAndContinue {
    public static void main(String[] args) {
        // break statement -> break out of a loop (stop)
        // continue -> skip current iteration of a loop (skip)

        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Enter a number: ");
        num = sc.nextInt();
        for(int i = 1; i <= num; i++){
            if(i == 3){
//                break;
                continue;
            }
            System.out.print(i + " ");
        }
        sc.close();
    }
}
