package programs;

import java.util.Arrays;

public class Prog16_How_to_check_the_equality_of_two_arrays {

	public static void main(String[] args) {

		int a1[] = { 5, 6, 8, 9, 10,11 };
		int a2[] = { 5, 6, 7, 9, 10 };

		// Approach 1 Using Arrays Equal Method
		/*
		 * boolean status = Arrays.equals(a1, a2);
		 * 
		 * if(status==true) { System.out.println("Arrays are equal"); } else {
		 * System.out.println("Arrays are not equal"); }
		 */

		// Approach 2
		boolean status = true;
		if (a1.length == a2.length) {
			for (int i = 0; i < a1.length; i++) {
				if (a1[i] != a2[i]) {
					status = false;
				}
			}
		} else {
			status = false;
		}
		if(status==true)
		{
			System.out.println("Arrays are equal");
		}
		else {
			System.out.println("Arrays are not equal");
		}
			
	}

}
