package programs;

import java.util.Scanner;

public class Prog02_How_to_reverse_a_number {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		
		//Using algorithm				
		 int rev =0;
		 while(num!=0) 
		 { 
		 rev = rev*10 + num%10;
		 num = num/10; 		   
		 }
		 System.out.println("Reversed Number"+rev);
		 		
		//Using StringBuffer Class
		
		/*
		 * StringBuffer sb = new StringBuffer(String.valueOf(num)); 
		 * StringBuffer rev =sb.reverse(); 
		 * System.out.println("Reversed Number"+rev);
		 */
		
		//Using StringBuilder Class
		
		/*
		 * StringBuilder sb1 = new StringBuilder(); 
		 * sb1.append(num); 
		 * StringBuilder rev = sb1.reverse(); 
		 * System.out.println("Reversed Number"+rev);
		 */
	}

}
