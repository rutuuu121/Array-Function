/*
Q10. Write a Java function that returns the sum of all positive numbers present in an array.
*/

import java.util.*;
public class Q10_SumOfPositive{
	public static int sumPositive(int[] arr){
		int sum = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] > 0){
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
		
		System.out.println("Enter array elements: ");
		for(int i = 0; i < arr.length; i++){
			arr[i] = sc.nextInt();
		}
		System.out.println("Sum of positive numbers: "+sumPositive(arr));
	}
}	