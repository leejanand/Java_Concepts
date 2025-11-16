package programs;

public class Prog15_How_to_print_even_and_odd_numbers_from_an_array {

	public static void main(String[] args) {
		
		int a[] = {5,6,7,9,10};
		
		System.out.println("Even numbers in an array");
		for(int i=0;i<=a.length-1;i++)
		{
			 if(a[i]%2==0)
			 {
				 System.out.println(a[i]);
			 }
		}
		System.out.println("Odd numbers in an array");
		for(int i=0;i<=a.length-1;i++)
		{
			 if(a[i]%2!=0)
			 {
				 System.out.println(a[i]);
			 }
		}

	}

}
