package collection;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class G_LinkedHashMapExample {
	
	/*
	 * HashMap implementation class for Map
	 * It represents data in Key-Value pair
	 * Duplicate keys are not allowed in Map
	 * Duplicate values are allowed in Map
	 * Only one Null key is allowed
	 * The Insertion order is maintained 
	 * A value of the map can only be fetched using it's Key
	 * Default capacity 16
	 */
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,String> employeeMap = new HashMap<String,String>();
		employeeMap.put("Das", "Prakash");
		employeeMap.put("Anand", "Leej");
		employeeMap.put("Anand", "leejb");
		employeeMap.put("Kumar", "Arun");
		employeeMap.put("Justus", "Rapun");
		employeeMap.put(null, "Rapun");
		employeeMap.put(null, "charan");
	    employeeMap.put(null, null);
		System.out.println("Employee Map :"+employeeMap);
		
		LinkedHashMap<String,String> linkedemployeeMap = new LinkedHashMap<String,String>();
		linkedemployeeMap.put("Das", "Prakash");
		linkedemployeeMap.put("Anand", "Leej");
		linkedemployeeMap.put("Anand", "leejb");
		linkedemployeeMap.put("Kumar", "Arun");
		linkedemployeeMap.put(null, "Rapun");
		linkedemployeeMap.put(null, "charan");
		linkedemployeeMap.put(null, null);
		System.out.println("Linked Employee Map :"+linkedemployeeMap);
		
	}

}
