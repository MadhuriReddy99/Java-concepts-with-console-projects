public class NestedLoop {
    public static void main(String[] args) {
        // Nested loop -> A loop inside another loop

        int num = 5;
        for(int i = 1; i <= num; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j +" ");
            }
            System.out.println();
        }
    }
}
