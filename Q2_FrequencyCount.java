/*
Q2. Write a Java program to count the frequency of each element in an array using a function.
Example Input:
arr = {1, 2, 2, 3, 1, 4, 2}
Output:
1 → 2 times  
2 → 3 times  
3 → 1 time  
4 → 1 time
*/

import java.util.*;
public class Q2_FrequencyCount{
	public static void countOfFrequency(int[] arr){
		boolean visited[] = new boolean[arr.length];
		for(int i = 0; i < arr.length; i++){
			if(visited[i] == true)
				continue;
			int count = 1;
			for(int j = i + 1; j < arr.length; j++){
				if(arr[i] == arr[j]){
					visited[j] = true;
					count++;
				}
			}
            System.out.println(arr[i] + " ---> " + count + (count > 1 ? " times" : " time"));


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
		countOfFrequency(arr);
	}
}
	