import java.util.ArrayList;
import java.util.Scanner;

public class WrapperDemo {

    // Method to calculate sum using unboxing
    public static int calculateSum(ArrayList<Integer> numbers) {
        int sum = 0;
        for (Integer num : numbers) { // unboxing happens here
            sum += num; // Integer -> int (unboxing)
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter numbers separated by space:");
        String input = sc.nextLine();

        // Split input into tokens
        String[] tokens = input.split(" ");

        // Parse strings into int using parseInt() and autobox into Integer
        for (String token : tokens) {
            int primitiveValue = Integer.parseInt(token); // String -> int
            numbers.add(primitiveValue); // autoboxing int -> Integer
        }

        // Calculate sum (demonstrates unboxing)
        int sum = calculateSum(numbers);

        System.out.println("Numbers in ArrayList: " + numbers);
        System.out.println("Sum of numbers: " + sum);

        sc.close();
    }
}
