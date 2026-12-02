import java.util.Scanner;
public class CompoundInterestCalculator {
    public static void main(String[] args) {
        // COMPOUND INTEREST CALCULATOR.
        // CI = P(1 + R / N)^nt - P

        Scanner sc = new Scanner(System.in);
        double principal;
        double rate;
        double time;
        int years;
        double amount;

        System.out.print("Enter the principal amount: ");
        principal = sc.nextDouble();
        System.out.print("Enter the interest rate (in %): ");
        rate = sc.nextDouble() / 100;
        System.out.print("Enter the # of times compounded per year: ");
        time = sc.nextDouble();
        System.out.print("Enter the # of years: ");
        years = sc.nextInt();
        amount = principal * Math.pow(1 + rate / time, years * time);
        System.out.printf("The amount after %d years is: %.2f",years, amount );

        sc.close();
    }
}
