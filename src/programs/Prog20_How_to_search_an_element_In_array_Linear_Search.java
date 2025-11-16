package programs;

public class Prog20_How_to_search_an_element_In_array_Linear_Search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,20,40,50,60};
		int search_element = 80;
		boolean flag=false;
		
		for (int x:a)
		{
			if(x==search_element)

			{
			System.out.println("Element found");
			flag=true;
			break;
			}
		}
		if(flag==false)
		{
			System.out.println("Element not found");
		}
	}

}
