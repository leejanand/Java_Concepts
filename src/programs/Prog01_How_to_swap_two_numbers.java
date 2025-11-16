package programs;

import java.util.Scanner;

public class Prog01_How_to_swap_two_numbers {

	public static void main(String[] args) {
		
		int a=10, b=20;
		 
		System.out.println("Before swaping two numbers.." +a+" "+b);
		
		//Logic 1 Using Third variable
		int t=a;
		a=b;
		b=t;		
		System.out.println("After swapping two numbers.."+a+ " "+b);
		
		// Logic 2 Using + & - without using third variable
		
		a=a+b;
		b=a-b;
		a=a-b;		
		System.out.println("After swapping two numbers.."+a+ " "+b);
		
		// Logic 3 Using * & / without using third variable
		//Here a and b should not be zero
		
		a=a*b;
		b=a/b;
		a=a/b;	
		System.out.println("After swapping two numbers.."+a+ " "+b);
		
		// Logic 4 Using bitwise operator XOR (^)
		
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("After swapping two numbers.."+a+ " "+b);
		
		// Logic 5 Using Single Statement
		
		b=a+b-(a=b);
		System.out.println("After swapping two numbers.."+a+ " "+b);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number1:");
		int num1=sc.nextInt();
		System.out.println("Enter a Number2:");
		int num2=sc.nextInt();
		
		int temp=num1;
		num1=num2;
		num2=temp;
		System.out.println("After swapping two numbers.."+num1+ " "+num2);
	}

}
