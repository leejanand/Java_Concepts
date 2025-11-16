package concepts;

/*
 *for loop is a control flow statement used when you know in advance how many times you want to repeat 
 *a block of code.
 */
public class A08_Forloop {

	public static void main(String[] args) {
		
	
		/*//Example print 1..10 numbers
		for(int i=1;i<=10;i++)
		{	
			System.out.println(i);
		}*/
		//Example print 10 even numbers
		/*for(int i=2;i<=10;i+=2)
		{
			System.out.println(i);
		}*/
		//Example print 10 even or odd numbers
		/*
		 * for(int i=1;i<=10;i++)
		 *  {
		 *  if(i%2==0) 
		 *  { 
		 *  System.out.println(i+"-Even Number"); 
		 *  }
		 * else 
		 * { 
		 * System.out.println(i+"-Odd Number"); 
		 * } }
		 */
		//Example print 10 even or odd numbers reverse order desc
		for(int i=10;i>0;i--)
		{
			if(i%2==0) 
			{ 
			System.out.println(i+"-Even Number");
			}
			else 
			{
			System.out.println(i+"-Odd Number"); 
			} 
		}
	}

}


// Bike -------- source, destination, fuel - for loop
// Bus  -------- go and get ticket - do while 
// flight ------ get ticket and go - while loop
