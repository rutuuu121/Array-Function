/*
Q4.Write a Java program to check if two arrays are equal (same elements in same order) using a function.
Example Input:
a = {1, 2, 3, 4}
b = {1, 2, 3, 4}
Output:
Arrays are equal.
*/
import java.util.*;
public class Q4_EqualArray{
	public static boolean arrayEqual(int[] a, int[] b){
		if(a.length != b.length){
			return false;
		}
		for(int i = 0; i < a.length; i++){
			if(a[i] != b[i]){
				return false;
			}
		}
		return true;
	}

	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first array size: ");
		int n1 = sc.nextInt();
		int[] arr1 = new int[n1];
		System.out.println("Enter elements of first array: ");
		for(int i = 0; i < n1; i++){
			arr1[i] = sc.nextInt();
		}
		
		System.out.println("Enter second array size: ");
		int n2 = sc.nextInt();
		int[] arr2 = new int[n1];
		System.out.println("Enter elements of second array: ");
		for(int i = 0; i < n1; i++){
			arr2[i] = sc.nextInt();
		}
		if(arrayEqual(arr1, arr2)){
			System.out.println("Arrays are equals");
		}
		else{
			System.out.println("Arrays are not equals");
		}
	}
}
		
		