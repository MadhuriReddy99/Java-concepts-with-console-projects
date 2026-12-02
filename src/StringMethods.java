import java.util.Locale;
import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        // STRING --> String is immutable class once it is declared we can't modify it again.

        Scanner sc = new Scanner(System.in);
        String name;
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        int length = name.length();
        String upperCase = name.toUpperCase(Locale.ROOT);
        String lowerCase = name.toLowerCase(Locale.ROOT);
        // subString() -> used to extract a part of a string for that we need to give starting and ending indices.
        String subString = name.substring(0,5);
        char letter = name.charAt(2);
        int index = name.indexOf('d');
        int lastIndex = name.lastIndexOf("d");
        String replace = name.replace("i","a");
        String trim = name.trim();

        System.out.println(length);
        System.out.println(upperCase);
        System.out.println(lowerCase);
        System.out.println(subString);
        System.out.println(letter);
        System.out.println(index);
        System.out.println(lastIndex);
        System.out.println(replace);
        System.out.println(trim);

        // isEmpty() method
        if(name.isEmpty()){
            System.out.println("Your name is empty!");
        }else{
            System.out.println("Hello "+name);
        }

        // contains() method
        if(name.contains(" ")){
            System.out.println("Your name contains a space.");
        }else{
            System.out.println("Your name doesn't contain a space.");
        }

        // equals() method
        if(name.equals("madhuri")){
            System.out.println("Both strings are equal.");
        }else{
            System.out.println("Both strings are not equal.");
        }

        // eqaulsIgnoreCase() method
        if(name.equalsIgnoreCase("madhuri")){
            System.out.println("Both strings are equal.");
        }else{
            System.out.println("Both strings are not equal.");
        }
    }
}
