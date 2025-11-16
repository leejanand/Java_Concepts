package collection;

import java.util.LinkedHashSet;

public class D_LinkedHashSetExample {
	
	/*
	 * Insertion order is  maintained
	 * Duplicate values are not allowed
	 * Effective for search operation bcoz data are stored in hashcode
	 * Underlying Data structure is Hash table and Linked list
	 * Default capacity is 16	
	 */

	public void LinkedHashsetoperationsexample()
	{
		LinkedHashSet<String> linkedhashset = new LinkedHashSet<String>();
		linkedhashset.add("A");
		linkedhashset.add("B");
		linkedhashset.add("C");
		linkedhashset.add("D");
		linkedhashset.add("E");
		linkedhashset.add("F");
		linkedhashset.add("10");
		linkedhashset.remove("10");
		System.out.println("Insertion order preserved LinkedHashSet "+linkedhashset);
		System.out.println("Size "+linkedhashset.size());
		LinkedHashSet<String> linkedhashset2 = new LinkedHashSet<String>();
		//addall()
		System.out.println(linkedhashset2.addAll(linkedhashset));
		System.out.println("LinkedHashSet2 "+linkedhashset2);
		linkedhashset.add("G");
		linkedhashset.add("H");
		//retainall()
		System.out.println("LinkedHashSet2 "+linkedhashset.retainAll(linkedhashset2));
		System.out.println("LinkedHashSet2 "+linkedhashset2.retainAll(linkedhashset));
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D_LinkedHashSetExample linkedhastset = new D_LinkedHashSetExample();
		linkedhastset.LinkedHashsetoperationsexample();
	}

}
