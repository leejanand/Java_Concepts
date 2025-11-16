package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;


public class C_HashSetExample {
	
	/*
	 * Insertion order is not maintained
	 * Duplicate values are not allowed
	 * Effective for search operation bcoz data are stored in hashcode
	 * Underlying Data structure is Hash table
	 * Default capacity is 16
	 */

	
	public void Hashsetoperationsexample()
	{
		HashSet<String> hashset = new HashSet<String>();
		hashset.add("A");
		hashset.add("B");
		hashset.add("C");
		hashset.add("D");
		hashset.add("E");
		hashset.add("F");
		hashset.add("A");// the return type of add() is boolean. since A is already there, it will retun false
		hashset.add(null);
		hashset.add("G");
		
		
		System.out.println("Contents of HashSet "+hashset);
		hashset.remove(null);
		System.out.println("Contents of HashSet "+hashset);
		System.out.println("Contents of HashSet contains A :"+hashset.contains("A"));
		System.out.println(hashset.remove("C"));
		System.out.println("Contents of HashSet after remove C :"+hashset);
		System.out.println(hashset.hashCode());
		HashSet<String> anotherhashset = new HashSet<String>();
		anotherhashset.addAll(hashset);
		System.out.println("Contents of Another HashSet "+anotherhashset);
	}
	
	public void Iterator() {


		HashSet<String> hashset = new HashSet<String>();
		hashset.add("A");
		hashset.add("B");
		hashset.add("C");
		hashset.add("D");
		hashset.add("E");
		hashset.add("F");
		
		
		Iterator<String> iterator = hashset.iterator();
		while(iterator.hasNext()) {
			System.out.println("Iterate using iterator :"+iterator.next());
		}
		
	}
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		C_HashSetExample hashset= new C_HashSetExample();
		hashset.Hashsetoperationsexample();
		hashset.Iterator();
	}

}
