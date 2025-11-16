package collection;

import java.util.Iterator;
import java.util.TreeSet;

public class E_TreeSetExample {

	/*
	 * Insertion order is  not maintained
	 * Duplicate values and null values are not allowed
	 * elements retrieved on natural sorting order
	 * Underlying Data structure is binary search tree	
	 */

	public void TreeSetOperationExample()
	{
		TreeSet<Integer> treeset = new TreeSet<Integer>();
		treeset.add(10);
		treeset.add(8);
		treeset.add(1);
		treeset.add(3);
		treeset.add(7);
		treeset.add(9);
		treeset.add(4);

		System.out.println("Elements are sorted on ascendening order  :"+treeset);
		//first()
		System.out.println("First Element is :" +treeset.first());
		//last()
		System.out.println("Last Element is :" +treeset.last());
		//headset()
		System.out.println("Values lesser than given value :" +treeset.headSet(4));
		//tailset()
		System.out.println("Values equal to and higher than given value :" +treeset.tailSet(8));
		//subset()
		System.out.println("Subset values :" +treeset.subSet(3, 9));
		//comparator()
		System.out.println("Comparator returns null if the sorting is default natural order and we have not mentioned any order :" +treeset.comparator());

		System.out.println("Higher it get next higher value :"+treeset.higher(3));
		System.out.println("Lower it get next lower value :"+treeset.lower(3));
		System.out.println("Poll first it retrieve first value and delete it from set :"+treeset.pollFirst());
		System.out.println("Poll Last it retrieve last value and delete it from set :"+treeset.pollLast());
		System.out.println("After polling :"+treeset);
		System.out.println("Descending order :"+treeset.lower(3));
		System.out.println("---------------------------------------------------------------");
		//normal iterator
		Iterator<Integer> iterator = treeset.iterator();
		while(iterator.hasNext()) {
			System.out.println("Iterate using normal iterator :"+iterator.next());
		}
		System.out.println("---------------------------------------------------------------");
		//Descending iterator
		Iterator<Integer> desciterator = treeset.descendingIterator();
		while(desciterator.hasNext()) {
			System.out.println("Iterate using descending iterator :"+desciterator.next());
		}
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		E_TreeSetExample treeset = new E_TreeSetExample();
		treeset.TreeSetOperationExample();
	}

}
