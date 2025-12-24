/*
Q3. Write a Java program to reverse an array using a function.
Example Input:
arr = {5, 10, 15, 20, 25}
Output:
Reversed Array: 25 20 15 10 5
*/

import java.util.*;
public class Q3_ReverseArray{
	
	public static void reversedArray(int arr[]){
		int start = 0, end = arr.length-1;
		while(start < end){
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
		System.out.println("Reversed array: ");
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i]+" ");
		}
	}
		
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter "+n+" elements: ");
		for(int i = 0; i < arr.length; i++){
			arr[i] = sc.nextInt();
		}
		reversedArray(arr);
	}
}