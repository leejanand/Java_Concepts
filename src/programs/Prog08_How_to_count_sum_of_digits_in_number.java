package programs;

import java.util.Scanner;

public class Prog08_How_to_count_sum_of_digits_in_number {

	public static void main(String[] args) {
		
		System.out.println("Enter a Number:");
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int sum = 0;

	        while (num > 0)
	        {
	            sum = sum+ num%10;
	            num = num/10;
	        }
	        
	    System.out.println("Sum_of_digits_in_number is "+sum);
		
	}

}
