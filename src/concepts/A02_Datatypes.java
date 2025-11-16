package concepts;
/*
 A data type defines the kind of data a variable can store and determines how much memory it occupies 
 and what operations can be performed on it.

1. Primitive Data Types
There are 8 primitive data types:

Data Type	Size	Example Value			Description
byte		1 byte			120				Stores small integers (-128 to 127)
short		2 bytes			3000			Stores medium integers (-32,768 to 32,767)
int			4 bytes			100000			Stores large integers
long		8 bytes			1000000000L		Stores very large integers
float		4 bytes			3.14f			Stores decimal numbers (single precision)
double		8 bytes			3.14159			Stores decimal numbers (double precision)
char		2 bytes			'A'				Stores a single character (Unicode)
boolean		1 bit			true / false	Stores logical values

2. Non-Primitive (Reference) Data Types

These refer to objects and are more complex.

Examples:
String → "Hello World"
Arrays → {1, 2, 3, 4}
Classes and Objects
Interfaces

 */

public class A02_Datatypes {

	public static void main(String[] args) {
	
		int a=200,b=300;
		
		System.out.println("the value of a is:"+a);
		System.out.println("the value of b is:"+b);
		System.out.println(a+b);
		
		System.out.println("the sum of a and b is:"+(a+b));
		
	byte by=125;
	System.out.println(by);
	
	short sh=3535; 
	System.out.println(sh);	
	
	long l=1000000000L;
	System.out.println(l);
	
	float s=3.14f;
	System.out.println(s);
	
	double d=3.14159;
	System.out.println(d);
	
	char c='z';
	System.out.println(c);
		
	boolean b1=true;
	System.out.println(b1);
	
	String name ="leej";
	System.out.println(name);
	
	}

}
