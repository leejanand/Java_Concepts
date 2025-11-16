package concepts;

/*
 * String is immutable cannot change original value of string
 * String Buffer mutable can change original value of string
 * String Builder mutable can change original value of string
 */
public class A15_StringVsStringBufferVsStringBuilder {

	public static void main(String[] args) {
		
		// String immutable
		String s= "welcome";
		s.concat("to java");
		System.out.println(s);
		
		// String Buffer is mutable
		StringBuffer sb = new StringBuffer("welcome");
		sb.append("to java");
		System.out.println(sb);
		
		// String Builder is mutable
		StringBuilder sbi = new StringBuilder("welcome");
		sbi.append("to java");
		System.out.println(sbi);
		
	}

}
