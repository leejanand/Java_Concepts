package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class A_ArrayListExample {

	/*
	 * Insertion order is maintained
	 * Duplicate values are allowed
	 * Effective for search operation
	 * Worst for insertion and deletion
	 * Underlying Data structure is resizable or growable array
	 * Default capacity is 10
	 */


	public void araylistoperartionsexample()
	{
		List <String> arrayList = new ArrayList<String>();
		arrayList.add("Audi");
		arrayList.add("Benz");
		arrayList.add("Bmw");
		arrayList.add("Benz");
		arrayList.add("Roles royce"); // add value to arraylist
		System.out.println("Array List 1: "+arrayList);
		System.out.println("Array List 1 Get Audi: "+arrayList.get(0)); // access specific element
		System.out.println("Array List 1 Index of Benz: "+arrayList.indexOf("Benz"));
		System.out.println("Array List 1 Last Index of Benz :"+arrayList.lastIndexOf("Benz"));
		System.out.println("Array List 1 Index of Maruti :"+arrayList.indexOf("Maruti"));

		List <String> anotherList = new ArrayList<String>();
		anotherList.addAll(arrayList);
		System.out.println("Array List 2: "+anotherList);
		anotherList.clear();
		System.out.println("Array List 2 Clear: "+anotherList);
		arrayList.remove(1); // remove element from arraylist
		System.out.println("Array List 1 remove second value :"+arrayList);
		arrayList.remove("Roles royce");
		System.out.println("Array List 1 remove Roles royce :"+arrayList);
		arrayList.add(null);
		System.out.println("Array List 1 add null :"+arrayList);

		arrayList.set(0, "honda"); // modify element in the arraylist
		System.out.println("Array List 1 Update Audi to Honda:"+arrayList);

		System.out.println("check Array List 1 is empty:"+arrayList.isEmpty());
	}
	//Iterate
	public void Iterateusingloops() {

		List <String> arrayList = new ArrayList<String>();
		arrayList.add("Audi");
		arrayList.add("Benz");
		arrayList.add("Bmw");
		arrayList.add("Benz");
		arrayList.add("Roles royce");

		//iterate using for each loop
		for (String string : arrayList) {
			System.out.println("Iterate using For Each loop :" +string);
		}
		//iterate using normal for loop
		for (int i = 0; i < arrayList.size(); i++) {
			System.out.println("Iterate using normal for Loop :" +arrayList.get(i));
		}

		System.out.println("-----------------------------------------------------");

		//iterate using list iterator next and previous
		ListIterator<String> list_iterator = arrayList.listIterator();
		while (list_iterator.hasNext()) {
			System.out.println("Iterate using List iterator Next :"+list_iterator.next());

		}

		while (list_iterator.hasPrevious()) {
			System.out.println("Iterate using List iterator Previous :"+list_iterator.previous());

		}

		System.out.println("-----------------------------------------------------");

		//iterate using iterator
		Iterator<String> iterator = arrayList.iterator();

		while(iterator.hasNext()) {
			System.out.println("Iterate using iterator Next :"+iterator.next());
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A_ArrayListExample example = new A_ArrayListExample();
		example.araylistoperartionsexample();
		example.Iterateusingloops();
	}

}
