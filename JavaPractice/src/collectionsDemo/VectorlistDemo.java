package collectionsDemo;

import java.util.Vector;

public class VectorlistDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Object> vl=new Vector<Object>();
		vl.add(13);
		vl.add(7.5f);
		vl.add(658275892375l);
		vl.add(null);
		vl.add("test");
		vl.add('j');
		vl.add(null);
		vl.add(67);
		vl.add(22.9f);
		vl.add(true);
		vl.add(13);
		vl.add('s');
		System.out.println("Elements of the vector list "+vl);
		System.out.println("Size of the vector list "+vl.size());
		vl.remove(null);
		System.out.println("Elements of the vector list "+vl);
		System.out.println("Size of the vector list "+vl.size());
	}

}
