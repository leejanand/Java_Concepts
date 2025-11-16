package important_programs;

import java.util.ArrayList;
import java.util.List;

public class Reverse_A_String {
	
	public void usingBuffer()
	{
		  String S1="leej"; 
		  StringBuffer buffer = new StringBuffer();
		  buffer.append(S1); 
		  System.out.println(buffer.reverse());
		 
	}

	public void usingOwnLogic1()
	{
		String str = "ABCDEFG";
		String rev = "";
		int len = str.length();
		for(int i=len-1;i>=0;i--)
		{
			rev = rev + str.charAt(i);
		}
		System.out.println("Reveresed String "+rev);
	}
	public void usingOwnLogic2()
	{
		String S2="leej";
		char[] characterArray =S2.toCharArray();
		String reversed ="";
		for(int i=characterArray.length-1;i>=0;i--)
		{
			reversed = reversed + characterArray[i];
		}
		System.out.println(reversed);
	}

	public void usingcollections()
	{
		String S3="leej";
		char[] array =S3.toCharArray();
		List<Character> list = new ArrayList<Character>();
		
		
	}
	public static void main(String[] args)
	
	
	{
		Reverse_A_String rev = new Reverse_A_String();
		rev.usingBuffer();
		rev.usingOwnLogic1();
		rev.usingOwnLogic2();
		rev.usingcollections();
		
	}
}
