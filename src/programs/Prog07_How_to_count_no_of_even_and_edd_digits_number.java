package programs;

import java.util.Scanner;

public class Prog07_How_to_count_no_of_even_and_edd_digits_number {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		
		int evenCount = 0; // Counter for even digits
		int oddCount = 0; // Counter for odd digits

	        while (num>0) 
	        {
	            int rem= num%10; // Get the last digit
	            
	            if(rem%2==0)
	            { 	
	            evenCount++; // Increment even counter
	            }
	            else
	            {
	            	oddCount++; // Increment odd counter
	            }
	            num=num/10;
	        }
	        System.out.println("No_of_even_Number is "+evenCount);
	        System.out.println("No_of_even_Number is "+oddCount);
	}

}
