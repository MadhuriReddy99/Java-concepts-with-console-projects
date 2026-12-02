import java.util.Random;
public class RandomClass {
    public static void main(String[] args) {

        // RANDOM CLASS --> Using random we can get random number for every execution from a range(range is not mandetory).
        Random random = new Random();  // random is a reference object
        int number1;
        int number2;
        int number3;
        double number4;
        boolean isStudent;
        number1 = random.nextInt();
        number2 = random.nextInt(1, 5);
        number3 = random.nextInt(1, 5);

        number4 = random.nextDouble(1,5);
        isStudent = random.nextBoolean();
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);

        System.out.println(number4);
        System.out.println(isStudent);
    }
}
