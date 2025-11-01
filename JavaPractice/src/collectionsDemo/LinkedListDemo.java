package collectionsDemo;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList <Object>ll=new LinkedList<Object>();
		ll.add(13);
		ll.add(7.5f);
		ll.add(658275892375l);
		ll.add(null);
		ll.add("test");
		ll.add('j');
		ll.add(null);
		ll.add(67);
		ll.add(22.9f);
		ll.add(true);
		ll.add(13);
		ll.add('s');
		System.out.println("Elements of linked list "+ll);
		System.out.println("Size of the linked list "+ll.size());
		ll.remove("test");
		System.out.println("Size of the linked list "+ll.size());
		System.out.println("Elements of linked list "+ll);
		System.out.println("10th element of the linked list "+ll.get(7));
	}

}
