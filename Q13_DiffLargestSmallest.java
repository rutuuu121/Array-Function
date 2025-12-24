/*
Q13. Write a Java program to calculate the difference between 
the largest and smallest numbers in an array.
Return that difference.
*/

import java.util.*;

public class Q13_DiffLargestSmallest {
    
    // Function to calculate the difference
    public static int findDifference(int[] arr) {
        int max = arr[0];
        int min = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
            if (arr[i] < min)
                min = arr[i];
        }
        
        return max - min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        int diff = findDifference(arr);
        System.out.println("Difference between largest and smallest: " + diff);
        
        sc.close();
    }
}
