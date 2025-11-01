package collectionsDemo;

import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeSet ts=new TreeSet();
		//ts.add(null); --->null pointer exception
		//ts.add("Jothika");---> different datatypes so class cast exception
		ts.add(12);
		ts.add(55);
		ts.add(67);
		ts.add(23);
		ts.add(456);
		ts.add(99);
		//ts.add(null);
		ts.add(88);
		//ts.add(456); --->duplicate value 
		ts.add(77);
		
		System.out.println("Elements of the treeset "+ts);
		System.out.println("Size of the treeset "+ts.size()); 
		ts.remove(67);
		System.out.println("Elements of the treeset "+ts);
	}

}
