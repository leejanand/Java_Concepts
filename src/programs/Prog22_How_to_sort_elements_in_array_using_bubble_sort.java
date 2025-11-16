package programs;

import java.util.Arrays;
import java.util.Scanner;

public class Prog22_How_to_sort_elements_in_array_using_bubble_sort {

	public static void main(String[] args) {
		
		int a[] = new int[5];
		Scanner sc = new Scanner(System.in);
		
		for(int i=0;i<=a.length-1;i++)
		{
		System.out.println("Enter a Number:");
		 a[i]=sc.nextInt();
		}
		System.out.println("Before Sorting Array Elements are"+Arrays.toString(a));
		
		for(int j=0;j<a.length-1;j++)
		{
			for(int k=0;k<a.length-1;k++)
			{
				if(a[k]>a[k+1])
				{
				int temp= a[k];
				a[k]=a[k+1];
				a[k+1]=temp;
				}
			}
		}
		System.out.println("After Sorting Array Elements are"+Arrays.toString(a));
	}

}
