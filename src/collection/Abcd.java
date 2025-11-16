package collection;

import java.util.HashMap;
import java.util.Map;

public class Abcd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String textReference= "This this is is done by Saket Saket";
		String[] splitWords=textReference.split(" ");
		Map<String, Integer> mp = new HashMap<>();
		for(String words : splitWords)
		{Integer value  = mp.get(words);
		if(value==null){
		mp.put(words,1);
		}
		else
		{
		mp.put(words,value+1);
		}
		
	}
		System.out.println(mp);
	}
}
