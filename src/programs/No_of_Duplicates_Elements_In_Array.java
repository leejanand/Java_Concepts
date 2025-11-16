package programs;

import java.util.Scanner;

public class No_of_Duplicates_Elements_In_Array {

	public static void main(String[] args) {
		int a[]= {10,30,50,60,70,50,30,20,60,30};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		int count=0;
		
		for (int x:a)
		{
			if(x==num)
			{
				count++;
			}			
		}
		if(count>1)
		{
		System.out.println("No of duplicates"+count);
		}
		else
		{
			System.out.println("No duplicates");
		}

	}

}
