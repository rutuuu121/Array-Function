/*
Q7. Write a Java program to return the smallest number from an array using a function.
*/

import java.util.*;
public class Q7_SmallestEle{
	public static int findSmallest(int[] arr){
		int small = arr[0];
		for(int i = 0; i < arr.length; i++){
			if(arr[i] < small){
				small = arr[i];
			}
		}
		return small;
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
		System.out.println("Smallest elements: "+findSmallest(arr));
	}
}
		