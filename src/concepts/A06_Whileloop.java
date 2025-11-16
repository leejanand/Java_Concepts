package concepts;

/*
 * The while loop is a control flow statement in programming that repeatedly executes a block of code 
 * as long as a given condition is true.
 */

public class A06_Whileloop {

	public static void main(String[] args) {
		
		// example print 1..10 numbers
		/*
		 * int i = 1; // initialization
		 * 
		 * while(i<=10) // condition 
		 * { 
		 * System.out.println(i); i++; // inc 
		 * }
		 */
		
		// example print even numbers
		
		// Approach 1
		/*
		 * int i = 2; 
		 * while(i<=10) 
		 * { 
		 * System.out.println(i); 
		 * i+=2; 
		 * }
		 */
		// Approach 2
		/*
		 * int i = 1; 
		 * while(i<=10)
		 * { 
		 * if(i%2==0) 
		 * { 
		 * System.out.println(i); 
		 * } 
		 * i++;
		 * }
		 */
		//example print 10 even or odd numbers
		/*
		 * int i = 1;
		 * while(i<=10) 
		 * { 
		 * if(i%2==0) 
		 * { 
		 * System.out.println(i+"-Even Number");
		 * }
		 * else 
		 * {
		 *  System.out.println(i+"-Odd Number"); 
		 *  } 
		 *  i++;
		 * 
		 * }
		 */
		//example print 10 even or odd numbers reverse order
		int i = 10;
		while(i>=1)
		{
			if(i%2==0)
			{
				System.out.println(i+"-Even Number");
			}
			else
			{
				System.out.println(i+"-Odd Number");
			}
			i--;
			
		}
	}

}
