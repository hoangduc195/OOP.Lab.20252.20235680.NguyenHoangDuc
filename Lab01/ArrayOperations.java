import java.util.Arrays;
import java.util.Scanner;
public class ArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] my_array;
        System.out.println("Do you want to (1) Use constant array or (2) Enter from keyboard?");
        int choice = sc.nextInt();
        if (choice == 2) {
            System.out.print("Enter the size of the array: ");
            int n = sc.nextInt();
            my_array = new int[n];
            System.out.println("Enter the elements:");
            for (int i = 0; i < n; i++) {
                my_array[i] = sc.nextInt();
            }
        } else {
            my_array = new int[]{1789, 2035, 1899, 1456, 2013};
            System.out.println("Using constant array: " + Arrays.toString(my_array));
        }
        Arrays.sort(my_array);
        System.out.println("Sorted array: " + Arrays.toString(my_array));
        long sum = 0;
        for (int x : my_array) {
            sum += x;
        }
        double average = (double) sum / my_array.length;
        System.out.println("Sum of array elements: " + sum);
        System.out.printf("Average value: %.2f\n", average);
        sc.close();
    }
}