/*
/*
Q14. Write a Java program to find and return the sum of all elements 
placed at even index positions (0, 2, 4, …) in an array.
*/

import java.util.*;

public class Q14_SumEvenIndex {

    // Function to find sum of elements at even index positions
    public static int sumEvenIndex(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i += 2) {  // increment by 2
            sum += arr[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = sumEvenIndex(arr);
        System.out.println("Sum of elements at even index positions: " + result);

        sc.close();
    }
}
