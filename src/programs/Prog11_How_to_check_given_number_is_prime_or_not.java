package programs;
// Natural Number >1
// which has only two factors 1 and itself

// 1 and 19 Prime Number

import java.util.Scanner;

public class Prog11_How_to_check_given_number_is_prime_or_not {

	public static void main(String[] args) {
		
		System.out.println("Enter a Number:");
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int count =0;
		if(num>1)
		{
			for(int i=1;i<=num;i++)
			{
				if(num%i==0)
				{
					count++;
				}
			}
				if(count==2)
				{
					System.out.println("Given number is prime number");
				}
				else 
				{
				System.out.println("Given number is not an prime number");	
				}
			}
	}

}
