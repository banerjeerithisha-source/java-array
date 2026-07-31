public class ArrayExample {
    public static void main(String[] args) {

       
        int[] numbers = {10, 20, 30, 40, 50};

      
        System.out.println("First Element: " + numbers[0]);
        System.out.println("Third Element: " + numbers[2]);

        
        System.out.println("\nArray Elements:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }
    }
}