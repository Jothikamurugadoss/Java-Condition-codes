package stringDemo;

public class StringBufferDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuffer strb1=new StringBuffer("Selenium");
		StringBuffer strb2=new StringBuffer("Java");
		
		System.out.println(strb1.hashCode());
		System.out.println(strb2.hashCode());
		System.out.println(strb2.reverse());
	}

}
