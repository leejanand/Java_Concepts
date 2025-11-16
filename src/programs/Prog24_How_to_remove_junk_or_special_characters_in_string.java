package programs;

public class Prog24_How_to_remove_junk_or_special_characters_in_string {

	public static void main(String[] args) {
		
		String s ="—™️š›œžŸ¡¢£¤¥¦§º»¼½¾  ,!,Æ,0,`,9,R,},?,?,?,?,\",?,?,\",a,:,S,~,x,¡,¢,£,¤,¥,¦,§,¨,©,ª,«,¬,­,®,¯,°,±,²,³, latinstring1234567890";
		
		s.replaceAll("[^a-zA-Z-0-9]", "");
		
		s=s.replaceAll("[^a-zA-Z-0-9]", "");
		
		System.out.println("After Removing Junk Characters " +s);
	}

}
