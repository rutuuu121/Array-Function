/*
Q5. Write a Java program that finds the sum of even and odd elements in an array using functions.
Example Input:
arr = {10, 15, 8, 7, 9, 12}
Output:
Sum of Even: 30  
Sum of Odd: 31
*/

import java.util.*;
public class Q5_SumEvenOdd{
	
	public static int sumOfEven(int[] arr){
		int sum = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] % 2 == 0){
				sum = sum +arr[i];
			}
		}
		return sum;
	}
	public static int sumOfOdd(int[] arr){
		int sum = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] % 2 != 0){
				sum = sum + arr[i];
			}
			
		}
		return sum;
		
	}
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		System.out.println("Enter elements of array: ");
		for(int i = 0; i < arr.length; i++){
			arr[i] = sc.nextInt();
		}
		int evenSum = sumOfEven(arr);
		int oddSum = sumOfOdd(arr);
		System.out.println("Sum of even number: "+evenSum);
		System.out.println("Sum of odd number: "+oddSum);
	}
}
