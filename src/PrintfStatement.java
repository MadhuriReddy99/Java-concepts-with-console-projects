public class PrintfStatement {
    public static void main(String[] args) {
        // printf statement --> A method is used to get a formatted output in a console.
        // %[flags][width][.precision][specifier-character]

        String name = "Spongebob";
        char firstLetter = 'S';
        int age = 29;
        double height = 60.5;
        boolean isEmployee = true;

        System.out.printf("Hello %s\n", name);
        System.out.printf("Your name starts with a %c\n", firstLetter);
        System.out.printf("You are %d years old\n",age);
        System.out.printf("You are height is %.1f inches tall\n",height);
        System.out.printf("Employed: %b\n\n",isEmployee);

        System.out.printf("%s is %d years old\n",name,age);
        System.out.printf("His name starts with %c\n",firstLetter);
        System.out.printf("%s height is %.1f inches\n",name,height);

    }
}
