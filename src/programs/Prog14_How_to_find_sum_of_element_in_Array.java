package programs;

public class Prog14_How_to_find_sum_of_element_in_Array {

	public static void main(String[] args) {
		
		int a[] = {5,6,7,9,10};
		int sum = 0;
		
		for(int i=0;i<=a.length-1;i++)
		{
			sum = sum + a[i];
		}
		System.out.println("Sum_of_element_in_Array "+sum);
		
		/*
		 * for(int value:a)
		 * { 
		 * sum = sum+value; 
		 * }
		 * System.out.println("Sum_of_element_in_Array "+sum);
		 */
	}

}
