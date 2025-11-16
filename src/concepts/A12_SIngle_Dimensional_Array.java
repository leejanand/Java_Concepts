package concepts;

public class A12_SIngle_Dimensional_Array {

	public static void main(String[] args) {
	
		//declaring Array
		//Approach
		//approach 1
		
		/*int a[] = new int[5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		*/
		//approach 2
		int b[]= {100,200,300,400,500};
		
		//length of an array
		
		System.out.println(b.length);
		
		// read single value from an array
		
		System.out.println(b[4]);
		
		// read all values from an array
		
		//normal for loop
		
		for(int i=0;i<b.length;i++)
		{
			System.out.println(b[i]);
		}
		
		//enhanced for loop
		
		for(int x:b)
		{
			System.out.println(x);
		}
	}

}
