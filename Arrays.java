package binarySearch;

import java.util.Arrays;

public class Arraybs {

	public static void main(String[] args) {
		//Example integer array
		int[]arr= {10,20,30,40};
		
		//Sort the array before searching
		Arrays.sort(arr);
		
		//Perform binary Search for the specified values
		System.out.println("Search for the 20 in arr:"+Arrays.binarySearch(arr, 20));
		
		System.out.println("Search for 40 in arr"+Arrays.binarySearch(arr, 40));
	}
}
