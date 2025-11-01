package collectionsDemo;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Object> al=new ArrayList<Object>();
		al.add(78);
		al.add("Manual");
		al.add('T');
		al.add(true);
		al.add(3.5f);
		al.add(null);
		al.add(7468326675678d);
		al.add(null);
		al.add("Manual");
		al.add('T');
		al.remove(null);
		al.remove(null);
		System.out.println("ArrayList Elements"+al);
		System.out.println("7th element of the list"+al.get(7));
		
	}
	

}
