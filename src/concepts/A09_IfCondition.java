package concepts;

/*
if condition is a decision-making statement in programming.
It allows the program to execute a block of code only if a specified condition is true.
 */
public class A09_IfCondition {

	public static void main(String[] args) {
		
		int weekno =2;
		
		if(weekno==1)
		{
			System.out.println("Sunday");
		}
		else if(weekno==2)
		{
			System.out.println("Monday");
		}
		else if(weekno==3)
		{
			System.out.println("Tuesday");
		}
		else if(weekno==4)
		{
			System.out.println("Wednesday");
		}
		else if(weekno==5)
		{
			System.out.println("Thursday");
		}
		else if(weekno==6)
		{
			System.out.println("Friday");
		}
		else if(weekno==7)
		{
			System.out.println("Saturay");
		}
		else
		{
			System.out.println("Invalid week number");
		}
	}

}
