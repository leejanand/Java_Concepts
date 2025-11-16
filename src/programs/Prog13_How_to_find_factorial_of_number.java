package programs;

import java.util.Scanner;

// Factorial - A Factorial is a function that multiplies every number below it.
// For eg: 5! = 5*4*3*2*1

public class Prog13_How_to_find_factorial_of_number {

	public static void main(String[] args) {
		
		System.out.println("Enter a Number:");
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		long factorial = 1;
		
		for(int i=1;i<=num;i++)			
		{
			factorial = factorial*i;
		}
		System.out.println("Factorial of number is:"+factorial);	
	}
}
	

