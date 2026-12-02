public class Static {
    public static void main(String[] args) {

        // static = makes a variable or method belong to the class
        //          rather than to any specific object.
        //          commonly used for utility methods or shared resources.
        Friend friend1 = new Friend("Madhuri");
        Friend friend2 = new Friend("Srikanth");
        Friend friend3 = new Friend("Saritha");

//        System.out.println(friend1.numOfFriends);
//        System.out.println(friend2.numOfFriends);
//        System.out.println(friend3.numOfFriends);
        System.out.println(Friend.numOfFriends);
        Friend.showFriends();

        System.out.println(Math.round(3.95));

    }
}
