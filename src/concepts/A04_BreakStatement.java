package concepts;

public class A04_BreakStatement {

	/* The break statement is a control statement in programming that is used to immediately terminate 
	 * the execution of a loop or switch statement, and transfer control to the statement immediately 
	 * following that loop or switch.
	 */
	

	public static void main(String[] args) {
		
		for(int i=1;i<=10;i++)
		{	
			if(i==5) 
			{
				break;
			}
			
			System.out.println(i);
		}

	}

}
