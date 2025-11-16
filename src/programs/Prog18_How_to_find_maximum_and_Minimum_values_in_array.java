package programs;

public class Prog18_How_to_find_maximum_and_Minimum_values_in_array {

	public static void main(String[] args) {

		int a[] = { 5, 6, 8, 9, 10, 11 };

		int max = a[0];

		for (int i = 1; i < a.length; i++) {
			if (a[i] > max) {
				 max = a[i];
			}
		}
		System.out.println("Maximum_value_in_array is " + max);

		int min = a[0];

		for (int i = 1; i < a.length; i++) {
			if (a[i] < min) {
				min = a[i];
			}
		}
		System.out.println("Minimum_value_in_array is " + min);

	}

}
