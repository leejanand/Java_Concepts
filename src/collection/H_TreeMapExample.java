package collection;

import java.util.HashMap;
import java.util.TreeMap;

public class H_TreeMapExample {
	
	/*
	 * TreeMap is implementation class for Map
	 * Duplicate keys are not allowed in Map
	 * Duplicate values are allowed in Map
	 * Null key is not allowed
	 * Elements will be retrieved on natural sorting order
	 */

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<String,String> employeeMapcountry = new TreeMap<String,String>();
		employeeMapcountry.put("Orissa", "India");
		employeeMapcountry.put("Chennai", "India");
		employeeMapcountry.put("Coimbator", "India");
		employeeMapcountry.put("Kaniyakumari", "India");
		employeeMapcountry.put("India", "Tirunelveli");
		employeeMapcountry.put("India", "Salem");
		//employeeMapcountry.put(null, "xyxz");
		System.out.println(employeeMapcountry);
	}

}
