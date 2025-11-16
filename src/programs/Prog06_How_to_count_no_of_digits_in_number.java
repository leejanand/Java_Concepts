package programs;

import java.util.Scanner;

public class Prog06_How_to_count_no_of_digits_in_number
{
	public static void main(String[] args) 
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a Number:");
	long num=sc.nextLong();
	
	long count= 0;

        while (num > 0) 
        {
            num /= 10;
            count++;
        }    
    System.out.println("No_of_Digits_In_Number is "+count);
	} 
}	
