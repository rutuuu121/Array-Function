/*
Q1. Write a Java program to find the second largest number in an array using a function.
 Example Input:
 arr = {12, 45, 23, 51, 19, 8}
 Output:
 Second Largest: 45
Explanation:
Sort or traverse the array to find the largest and second largest values.
Function findSecondLargest() scans the array and updates two variables — first and second.
*/

import java.util.*;
public class Q1_SecondLarge{
	public static void secondLargest(int arr[]){
		int first = arr[0];
		int second = arr[0];
		
		for(int i = 1; i < arr.length; i++){
			if(arr[i] > first){
				second = first;
				first = arr[i];
			}
			else if(arr[i] > second && arr[i] != second){
				second = arr[i];
			}
		}
		System.out.println("Second largest number is: "+second);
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
		secondLargest(arr);
	}
}

		
		