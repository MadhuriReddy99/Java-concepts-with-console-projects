public class Array2D {
    public static void main(String[] args) {

        // 2D Array -> useful for storing a matrix of data.

//        String[] fruits = {"apple", "orange", "banana"};
//        String[] vegetables = {"potato", "onion", "carrot"};
//        String[] meats = {"chicken", "pork", "beef", "fish"};

        String[][] groceries = {{"apple", "orange", "banana"},
                {"potato", "onion", "carrot"},
                {"chicken", "pork", "beef", "fish"}};

        groceries[0][0] = "pineapple";
        groceries[1][0] = "okra";
        groceries[1][1] = "egg_plant";
        groceries[2][1] = "eggs";
        groceries[2][2] = "mutton";

        for (String[] foods : groceries) {
            for (String food : foods) {
                System.out.print(food + " ");
            }
            System.out.println();
        }
    }
}
