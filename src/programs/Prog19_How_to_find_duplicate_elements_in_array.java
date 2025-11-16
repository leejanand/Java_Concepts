package programs;

import java.util.HashSet;

public class Prog19_How_to_find_duplicate_elements_in_array {

	public static void main(String[] args) {
		String arr[] = { "java", "c", "c++", "python", "java", "Ruby", "JAVA" };
//Approach 1
		boolean flag1 = false;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					System.out.println("Duplicate Element found " + arr[i]);
					flag1 = true;
				}
			}

		}
		if (flag1 == false) {
			System.out.println("No duplicates found");
		}
		
//Approach 2
		boolean flag2 = false;
		HashSet <String>lang = new HashSet();
		
		for(String l:arr)
		{
			if(lang.add(l)==false) 
			{
				System.out.println("Duplicate Element found "+l);
				flag2 = true;
			}
		}
		if (flag2 == false) {
			System.out.println("No duplicates found");
		}
		
 	}
}
