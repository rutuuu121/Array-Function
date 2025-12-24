/*
Q9. Write a Java program to count how many even numbers are present in an array.
Return the count.
*/

import java.util.*;
public class Q9_EvenCount{
	public static int evenCount(int[] arr){
		int count = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] % 2 == 0){
				count++;
			}
		}
		return count;
			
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
		System.out.println("Present count of Even numbers: "+evenCount(arr));
	}
}
	
		