package concepts;

public class A13_Two_Dimensional_Array {

	public static void main(String[] args) {
		
		//declaring Array
		//Approach
		//approach 1		
		int a[][]= new int[3][2];
		
		a[0][0] = 100;
		a[0][1] = 200;
		
		a[1][0] = 300;
		a[1][1] = 400;
		
		a[2][0] = 500;
		a[2][1] = 600;
		
		//approach 2
		
		int b[][]= { {100,200},
					 {300,400},
					 {500,600}
		};
		// read single value from an array
		
		System.out.println(a[2][0]);
		
		//length of an array
		
		System.out.println("length of rows:" +b.length);
		System.out.println("length of columns:" +b[0].length);
		
		// read all values from an array
		//normal for loop
		for(int r=0;r<b.length;r++)
		{
			for(int c=0;c<b[0].length;c++)
			{
				System.out.print(b[r][c]+" ");
			}
			System.out.println();
		}
		
		
		  for(int arr[]:b) 
		  {
			for (int x:arr) {
				 System.out.print(x+" ");
			}
			System.out.println();
			  }
		 
	}

}
