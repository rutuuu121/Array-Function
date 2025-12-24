/*
Q6. Write a Java program to find and return the maximum element from an integer array.Use a function that returns the maximum value.
*/

import java.util.*;
public class Q6_MaxEle{
	public static int findMax(int[] arr){
		int max = arr[0];
		for(int i = 1; i < arr.length; i++){
			if(arr[i] > max){
				max = arr[i];
			}
		}
		return max;
	}
			
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array element: ");
		for(int i = 0; i < arr.length; i++){ 
			arr[i] = sc.nextInt();
		}
		System.out.println("Maximum element: "+findMax(arr));
	}
}
		
	