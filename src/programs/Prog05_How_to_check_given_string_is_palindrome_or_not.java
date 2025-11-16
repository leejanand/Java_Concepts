package programs;

import java.util.Scanner;

public class Prog05_How_to_check_given_string_is_palindrome_or_not {

	public static void main(String[] args) {
		
	System.out.println("Enter the String");	
	Scanner sc = new Scanner(System.in);
	String  str=sc.nextLine();
	
	String OrgStr = str;
	String rev ="";
	int len = str.length();
	for(int i=len-1;i>=0;i--)
	{
		rev = rev + str.charAt(i);
	}
	
	if(OrgStr.equals(rev))
	{
		System.out.println("Given String is palindrome");
	}
	else
	{
		System.out.println("Given String is not palindrome");
	}
	}

}
