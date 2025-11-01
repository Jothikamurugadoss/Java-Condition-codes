package oopsPractice;

public class InheritChild extends InheritParent{
	
	int var1=50;
	static String var2;
	
	public void m4()
	{
		System.out.println("child class method 4");
	}
	
	public void m5()
	{
		System.out.println("child class method 5");
	}
	
	public static void m6()
	{
		System.out.println("child class method 6");
	}
	
	public InheritChild()
	{
		System.out.println("child constructor");
	}
	
	public InheritChild(int a)
	{
		System.out.println("child class constructor with arguments");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InheritChild ch=new InheritChild();
		ch.m5();
		m6();
		ch.m4();
		ch.m1();
		ch.m2();
		m3();

	}

}
