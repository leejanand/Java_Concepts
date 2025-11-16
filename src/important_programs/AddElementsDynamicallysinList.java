package important_programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class AddElementsDynamicallysinList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		/*
		 * System.out.println("Enter the size of the array :"); int size = sc.nextInt();
		 */
		String myArray[] = new String[3];
		myArray[0] = "Leej";
		myArray[1] = "Rapun";
		myArray[2] = "Arun";
		/*
		 * System.out.println("Enter the elements of the array (Strings) :"); for(int
		 * i=0;i<size;i++) { myArray[i] = sc.next(); }
		 */
		
		System.out.println(Arrays.toString(myArray));
		List mylist = new ArrayList<String>(Arrays.asList(myArray));	
		//System.out.println("Enter no of elements to be added in list");
		//int size =sc.nextInt();
		System.out.println("Enter the element to be added");
		String element = sc.next();
		//for(int i=0;i<size;i++)
		
		mylist.add(element);
		myArray = (String[]) mylist.toArray(myArray);
		
		System.out.println("List values"+Arrays.toString(myArray));
		}

}
