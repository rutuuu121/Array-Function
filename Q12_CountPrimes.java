/*
Q12. Write a Java function to count how many prime numbers exist in an array.
Return the total count.
*/

/*
Q12. Write a Java function to count how many prime numbers exist in an array.
Return the total count.
*/

import java.util.*;

public class Q12_CountPrimes {

    // Function to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1)       // 0 and 1 are not prime
            return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    // Function to count total prime numbers in array
    public static int countPrimes(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (isPrime(arr[i]))
                count++;
        }
        return count;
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

        int primeCount = countPrimes(arr);
        System.out.println("Total prime numbers in array: " + primeCount);

        sc.close();
    }
}
