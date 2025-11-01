package collectionsDemo;

import java.util.LinkedHashSet;

public class LinkedhashDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedHashSet<Object> lhs=new LinkedHashSet<Object>();
		lhs.add(12);
		lhs.add(true);
		lhs.add(6487467l);
		lhs.add(56.9f);
		lhs.add("stock");
		lhs.add('A');
		lhs.add(null);
		lhs.add(12);
		lhs.add(null);
		System.out.println("Elements of the linked hash set "+lhs);
		System.out.println("Size of the linked hash set "+lhs.size());

	}

}
