package collection;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class B_LinkedListExample {

	/*
	 * Insertion order is maintained
	 * Duplicate values are allowed
	 * Effective for insertion and deletion 
	 * Worst for search operation
	 * Underlying data structure double linked list
	 * Default capacity is 10
	 */

	public void Linkedlistoperartionsexample()
	{
		LinkedList<Integer> linkedlist1 = new LinkedList<Integer>();
		linkedlist1.add(2);
		linkedlist1.add(3);
		linkedlist1.add(4);
		linkedlist1.add(4);
		linkedlist1.add(5);

		System.out.println("Linked List "+linkedlist1);

		//Add element to the first position
		linkedlist1.addFirst(1);
		System.out.println("Linked List after adding first :"+linkedlist1);

		//Add element to the last position
		linkedlist1.addLast(6);
		System.out.println("Linked List after adding last :"+linkedlist1);

		System.out.println("First value using get first :"+linkedlist1.getFirst());
		System.out.println("First value using index :"+linkedlist1.get(0));
		System.out.println("Third value of list using index :"+linkedlist1.get(3));

		//removeFirst and removeLast
		System.out.println("Remove First value :"+linkedlist1.removeFirst());
		System.out.println("Linked List after removing first :"+linkedlist1);
		System.out.println("Remove last value :"+linkedlist1.removeLast());
		System.out.println("Linked List after removing last :"+linkedlist1);

		//poll method and pollfirst() deletes the first element in the list
		System.out.println("Poll First value :"+linkedlist1.poll());
		System.out.println("Linked List after using poll :"+linkedlist1);
		System.out.println("Poll First value :"+linkedlist1.pollFirst());
		System.out.println("Linked List after using poll first :"+linkedlist1);
		System.out.println("Poll Last value :"+linkedlist1.pollLast());
		System.out.println("Linked List after using poll last :"+linkedlist1);

		linkedlist1.add(2);
		linkedlist1.add(3);
		linkedlist1.add(4);
		linkedlist1.add(4);
		linkedlist1.add(5);

		System.out.println("After adding values to linked list :"+linkedlist1);

		//removefirstOccurence
		linkedlist1.removeFirstOccurrence(4);
		System.out.println("After removing first occurence of 4 :"+linkedlist1);

		//removelastOccurenece
		linkedlist1.removeLastOccurrence(4);
		System.out.println("After removing last occurence of 4 :"+linkedlist1);
		
		//Update value
		linkedlist1.set(0, 1);
		System.out.println("Linked List 1 Update index of 1 to 2:"+linkedlist1);
		System.out.println("-----------------------------------------------------");
		
		
	}

	public void Iterateusingloops() {

		LinkedList<String> linkedlist2 = new LinkedList<String>();
		linkedlist2.add("a");
		linkedlist2.add("b");
		linkedlist2.add("c");
		linkedlist2.add("d");
		linkedlist2.add("e");

		//Iterate using for each loop

		for (String string : linkedlist2) {
			System.out.println("Iterate using For Each loop :" +string);
		}
		System.out.println("-----------------------------------------------------");
		
		//Iterate using normal for loop		
		for (int i = 0; i < linkedlist2.size(); i++) {
			System.out.println("Iterate using normal for Loop :" +linkedlist2.get(i));
		}
		System.out.println("-----------------------------------------------------");
		
		//Iterate using list iterator next and previous
		ListIterator<String> list_iterator = linkedlist2.listIterator();
		while (list_iterator.hasNext()) {
			System.out.println("Iterate using List iterator Next :"+list_iterator.next());

		}

		while (list_iterator.hasPrevious()) {
			System.out.println("Iterate using List iterator Previous :"+list_iterator.previous());

		}

		System.out.println("-----------------------------------------------------");
		//Iterate using iterator Next
		
		Iterator<String> iterator = linkedlist2.iterator();
		while(iterator.hasNext()) {
			System.out.println("Iterate using iterator Next :"+iterator.next());
		}
	}

public static void main(String[] args) {
	// TODO Auto-generated method stub
	B_LinkedListExample example = new B_LinkedListExample();
	example.Linkedlistoperartionsexample();
	example.Iterateusingloops();
}

}

