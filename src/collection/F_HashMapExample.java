package collection;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

import javax.swing.text.html.HTMLDocument.Iterator;

public class F_HashMapExample {

	/*
	 * Map is not child interface of collection and hence it is not considered to be a true collection
	 * It represents data in Key-Value pair
	 * Duplicate keys are not allowed in Map
	 * Duplicate values are allowed in Map
	 * Only one Null key is allowed
	 * The order is not maintained bcoz it uses hashing, so we can't predict the order
	 * A value of the map can only be fetched using it's Key
	 * Default capacity 16
	 * Examples : 
	 * Employeee ID(key) -> Employee name(value)
	 * Pincode(key) -> Town or city name(Value)
	 */
	public void HashMapOperations() {
		HashMap<Integer,String> employeeMap = new HashMap<Integer,String>();
		employeeMap.put(2, "Prakash");
		employeeMap.put(3, "Leej");
		employeeMap.put(1, "leej");
		employeeMap.put(4, "Arun");
		employeeMap.put(5, "Rapun");
		System.out.println("Employee Map :"+employeeMap);

		//to make a copy of existing map
		HashMap<Integer,String> duplicateMap = new HashMap<Integer,String>();
		duplicateMap.putAll(employeeMap);
		System.out.println("Duplicate Map :"+duplicateMap);

		//claer to delete the map contents
		duplicateMap.clear();
		System.out.println("After clearing :"+duplicateMap);

		//To check if a key is present or not in the map
		System.out.println("Does this map has key 1? :"+employeeMap.containsKey(1));

		//To check if a value is present or not in the map
		System.out.println("Does this map has value Leej? :"+employeeMap.containsValue("Leej"));

		//Clone the Map
		System.out.println("Cloned Map :"+employeeMap.clone());

		//Check Map is Empty or not 
		System.out.println("Is Empty ? :"+duplicateMap.isEmpty());

		//Fetch the set of keys [Note : here it is not list of keys, it's set of keys.
		//Because list will allow duplicates but set won't. keys should unique]
		System.out.println("Key Set fetch all keys :"+employeeMap.keySet());

		//Fetch a value
		System.out.println("Fetch one Value:"+employeeMap.get(3));

		//Fetch all the values
		System.out.println("Fetch All values :"+employeeMap.values());
		
		//Fetch all the keys
		System.out.println("Fetch all keyset:"+employeeMap.keySet());
		
		//Entry Set 
		Set<Entry<Integer, String>> entrySet = employeeMap.entrySet();
		System.out.println("Fetch All keys and values :"+entrySet);
		
		//enhanced for loop
		for(int k:employeeMap.keySet())
		{
			System.out.println(k+" "+employeeMap.get(k));
		}
		
		// using iterator
		
		java.util.Iterator<Entry<Integer, String>> it = employeeMap.entrySet().iterator();
		
		while(it.hasNext())
		{
			Entry<Integer, String> entry = it.next();
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		F_HashMapExample  hashmap = new F_HashMapExample();
		hashmap.HashMapOperations();
	}

}
