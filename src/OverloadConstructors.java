public class OverloadConstructors {
    public static void main(String[] args) {

        // overloaded constructors = It is a technique where a single class defines multiple constructors
        //                           with different parameter lists.
        //                           Enable objects to be initialized in various ways.
        User user = new User();
        User user1 = new User("Madhuri");
        User user2 = new User("Srikanth", "srikanth@gmail.com", 27);
        User user3 = new User("Namitha", "namitha@gmail.com");

        System.out.println(user.userName);
        System.out.println(user.email);
        System.out.println(user.age);

        System.out.println(user1.userName);
        System.out.println(user1.email);
        System.out.println(user1.age);

        System.out.println(user2.userName);
        System.out.println(user2.email);
        System.out.println(user2.age);

        System.out.println(user3.userName);
        System.out.println(user3.email);
        System.out.println(user3.age);

    }
}
