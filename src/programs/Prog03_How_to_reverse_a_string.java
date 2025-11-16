package programs;

import java.util.Scanner;

public class Prog03_How_to_reverse_a_string {

	public static void main(String[] args) {
		
		System.out.println("Enter the string to be reversed:");
		Scanner sc = new Scanner(System.in);
		String str=sc.nextLine();
		
		//Approach 1
		
		String rev = "";
		int len = str.length();
		for(int i=len-1;i>=0;i--)
		{
			rev = rev + str.charAt(i);
		}
		System.out.println("Reveresed String "+rev);
		
		//By Converting string to character array 
		
		String reverse ="";
		char a[]  =str.toCharArray();
		int leng = a.length;
		for(int i=leng-1;i>=0;i--)
		{
			reverse = reverse +a[i];
		}
		System.out.println("Reveresed String "+reverse);
		
		// Using String Buffer
		
		 StringBuffer buffer = new StringBuffer();
		 buffer.append(str); 
		 System.out.println(buffer.reverse());
		 
		// Using String Builder
			
			 StringBuilder builder = new StringBuilder();
			 builder.append(str); 
			 System.out.println(builder.reverse());
	}

}
