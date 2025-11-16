package programs;

public class Prog25_How_to_remove_white_spaces_in_a_string {

	public static void main(String[] args) {
		String s = "latin  string  12345  678 90";
		
		s.replaceAll("\\s", "");
		
		s=s.replaceAll("\\s", "");
		
		System.out.println("After removing_white_spaces_in_a_string " +s);

	}

}
