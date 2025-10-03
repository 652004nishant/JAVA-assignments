import java.util.ArrayList;
import java.util.Scanner;

public class SumUsingAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers separated by space:");
        String input = sc.nextLine();
        String[] tokens = input.split(" ");

        for (String token : tokens) {
            // Parsing string to int and autoboxing to Integer
            Integer num = Integer.parseInt(token);
            numbers.add(num);
        }

        // Calculate sum using unboxing
        int sum = 0;
        for (Integer num : numbers) {
            sum += num;  // unboxing happens automatically
        }

        System.out.println("Sum of integers: " + sum);
        sc.close();
    }
}
