package concepts;
/*
 * The continue statement in programming is a loop control statement used to skip the current iteration 
 * of a loop and move directly to the next iteration.
 */

public class A05_ContinueStatement {

	public static void main(String[] args) {
		
		for(int i=1;i<=10;i++)
		{	
			if(i==5|| i== 3 || i ==9) 
			{
				continue;
			}
			
			System.out.println(i);
		}

	}

}
