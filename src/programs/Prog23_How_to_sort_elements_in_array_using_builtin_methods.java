package programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Prog23_How_to_sort_elements_in_array_using_builtin_methods {

	public static void main(String[] args) {
		
		
		// Ascending order
		
		int a[] = {10,30,60,20,50,40,80};
		System.out.println("Before sorting "+Arrays.toString(a));
		Arrays.parallelSort(a);
		System.out.println("After sorting "+Arrays.toString(a));
		
		System.out.println("Before sorting "+Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("After sorting "+Arrays.toString(a));
		
		// Descending Order
		
		Integer a1[] = {10,30,60,20,50,40,80};
		System.out.println("Before sorting "+Arrays.toString(a1));
		Arrays.sort(a1,Collections.reverseOrder());
		System.out.println("After sorting "+Arrays.toString(a1));
		

	}

}
