package programs;

import java.util.Scanner;

public class Prog04_How_to_check_given_number_is_palindrome_or_not {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		
		//Using algorithm	
		 int org_num =num;
		 int rev =0;
		 
		 while(num!=0) 
		 { 
		 rev = rev*10 + num%10;
		 num = num/10; 		   
		 }
		 if(org_num==rev)
		 {
			 System.out.println("Palindrome Number" +org_num); 
		 }
		 else
		 {
			 System.out.println("Not an Palindrome Number");
		 }
	}

}
