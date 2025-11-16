package concepts;

import java.util.Arrays;

public class A14_String_Methods {

	public static void main(String[] args) {
				
		//length() - returns length of a string (number of characters)
		String s="welcome";
		s.length();
		System.out.println(s.length());//7
		System.out.println("welcome".length());//7
		
		//concat() - joining strings
		String s1 = "welcome";
		String s2 = "to java";
		String s3 = "automation";
		
		System.out.println(s1+s2);
		System.out.println(s1.concat(s2));
		
		System.out.println(s1+s2+s3);
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println(s1.concat(s2+s3));
		
		System.out.println("welcome"+"to java");
		System.out.println("welcome".concat("to java"));
		
		//trim() - reomves spaces right and left side 
		String st="   welcome   ";
		System.out.println(st);
		System.out.println("Before triming:"+st.length());
		
		
		System.out.println(st.trim());
		System.out.println("After triming:"+st.length());
		
		//charAt() - returns the character at string based on index 
		// Index starts from 0
		
		s="welcome";
		System.out.println(s.charAt(3));
		System.out.println(s.charAt(0));
		
		// contains() - returns true or false
		System.out.println(s.contains("wel"));
		System.out.println(s.contains("come"));
		System.out.println(s.contains("WEL"));
		System.out.println(s.contains("COME"));
		System.out.println(s.concat("welme"));
		
		// equals, equalsIgnoreCase() - comparing strings
		s1="welcome";
		s2="welcome";
		
		System.out.println(s1==s2); 
		System.out.println(s1.equals(s2));
		
		String sb1 = new String("welcome");
		String sb2 = new String("welcome");
		System.out.println(sb1==sb2); 			// compare the objects
		System.out.println(sb1.equals(sb2));	// compare the value of the objects
		
		System.out.println(s1==sb1);
		System.out.println(s1.equals(sb1));
		
		System.out.println(s1.equals("Welcome"));
		System.out.println(s1.equalsIgnoreCase("WELCOME"));
		
		//replace() - replace single or multiple(sequence) of characters in a string
		
		s="welcome to java selenium python ";
		System.out.println(s.replace('e', 'x'));		
		System.out.println(s.replace("selenium", "playwright"));
		
		//substring() extract  substring from the main string
		// starting index - 0
		// ending index - 1
		
		s="selenium";
		System.out.println(s.substring(1,5));
		System.out.println(s.substring(0,3));
		
		// toUpperCase() toLowerCase()
		
		s="Welcome";
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());

		//split() - spilit the string into multiple parts based on the delimeter
		s="abc@gmail.com";
		
		String a[] = s.split("@");
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		System.out.println(Arrays.toString(a));
		
		//ex1
		String amount = "$15,20,55";
		System.out.println(amount.replace("$", ""));
		System.out.println(amount.replace("$", "").replace(",", ""));
		
		//ex2
		
		s="abc,123@xyz";
		
		String arr1[] = s.split(",");
		System.out.println(Arrays.toString(arr1));
		
		String arr2[] = arr1[1].split("@");
		System.out.println(Arrays.toString(arr2));
		
		//ex3
		
		s="abc 123 xyz";
		
		String arr[] = s.split(" ");
		System.out.println(Arrays.toString(arr));
		
	}

}
