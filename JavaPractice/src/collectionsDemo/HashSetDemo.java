package collectionsDemo;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<Object> hs=new HashSet<Object>();
		hs.add(677);
		hs.add("Eclipse");
		hs.add('M');
		hs.add(null);
		hs.add(true);
		hs.add(9.55f);
		hs.add(635435858l);
		hs.add(null);
		hs.add(67);
		System.out.println("Elements of the hashset "+hs);
		System.out.println("Size of the Hashset "+hs.size());
		hs.remove('M');
		System.out.println("Elements of the hashset "+hs);
		System.out.println("Size of the Hashset "+hs.size());
		
	}

}
