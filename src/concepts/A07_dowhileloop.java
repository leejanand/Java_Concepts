package concepts;

/*
The do-while loop is a control flow statement that executes a block of code at least once, 
and then keeps repeating it as long as the given condition is true.
 */
public class A07_dowhileloop {

	public static void main(String[] args) {
	
		/*
		 * // example print 1..10 numbers
		 * 
		 * int i = 1; // initialization
		 *  do 
		 *  { 
		 *  System.out.println(i); 
		 *  i++; // inc }
		 * while(i<=10); // condition
		 */
	    // example print 10..1 numbers
				
		 		int i = 10; // initialization
				do
				{
					System.out.println(i); 
					 i--; // inc 
				}
				while(i>0); // condition
						  
	}

}
