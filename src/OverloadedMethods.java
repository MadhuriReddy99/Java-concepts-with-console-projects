public class OverloadedMethods {
    public static void main(String[] args) {

        // Overloaded Methods --> methods that share the same name but different parameters.
        // signature = name + parameters

        String pizza = toBakePizza("flat bread", "mozzarella", "pepperoni");
        System.out.println(pizza);

    }
    static String toBakePizza(String bread){
        return bread + " pizza";
    }
    static String toBakePizza(String bread, String cheese){
        return cheese + " " + bread + " pizza";

    }
    static String toBakePizza(String bread, String cheese, String toppings){
        return toppings + " " + cheese + " " + bread + " pizza";
    }
}
