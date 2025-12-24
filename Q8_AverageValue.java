/*
Q8. Write a Java function that returns the average value of all elements in an array.
*/

import java.util.*;
public class Q8_AverageValue{
	public static double findAvg(int[] arr){
		int avg = 0, sum = 0;
		for(int i = 0; i < arr.length; i++){
			sum = sum + i;
		}
		return (double)sum / arr.length;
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
		System.out.println("Average value: "+findAvg(arr));
	}
}
		