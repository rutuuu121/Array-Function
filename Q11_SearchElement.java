
/*
Q11. Write a Java program to search for an element in an array 
and return its index position. 
If the element is not found, return -1.
*/

import java.util.*;

public class Q11_SearchElement {
    
    // Function to search for an element
    public static int searchElement(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i; // return index if element found
        }
        return -1; // if not found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        
        int index = searchElement(arr, key);
        
        if (index != -1)
            System.out.println("Element found at index: " + index);
        else
            System.out.println("Element not found (-1)");
        
        sc.close();
    }
}
