package concepts;

/*
A variable is a container which can hold data 
which can be changed during program execution.

Key Points:

A variable has three main components:

Name (Identifier): The label you give to the storage (e.g., age, totalMarks).

Data Type: Defines what kind of data it can store (e.g., int, float, String).

Value: The actual data stored in it.

Variables make it easier to store, use, and manipulate data in programs.		
 */

public class A01_Variables {

	public static void main(String[] args) {


		//int a; // declaration
		//a=100; // assignment
		
		int a =100; // declaration + assignment
		
		System.out.println(a);
		
		a=200;
		
		System.out.println(a);
		
		// Approach 1 if all variables belongs to different data types
		
		/*
		 * int b=200; 
		 * int c=300; 
		 * int d=400;
		 */
		
		// Approach 2 if all variables belongs to same data type
		
		/*
		 * int b,c,d; 
		 * b=200; 
		 * c=300; 
		 * d=400;
		 */
		
		// Approach 3 if all variables belongs to same data type
		int b=200,c=300,d=400;
		
		System.out.println("the value of b is:"+b);
		System.out.println("the value of c is:"+c);
		System.out.println("the value of d is:"+d);
		
		System.out.println(b+" "+c+" "+d);
		
		
	}

}
