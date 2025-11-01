package oopsPractice;

public class InheritParent {
	
	int var1=50;
	static String var2;
	
	public void m1()
	{
		System.out.println("Parent class method 1");
	}
	public void m2()
	{
		System.out.println("Parent class method 2");
	}
	public static void m3()
	{
		System.out.println("Parent class method 3");
	}
	public InheritParent()
	{
		System.out.println("parent constructor");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		new InheritParent().m1();
		m3();

	}

}
