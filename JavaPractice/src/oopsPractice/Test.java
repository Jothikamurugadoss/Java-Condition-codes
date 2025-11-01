package oopsPractice;

public abstract class Test {

	static int a=10;
	int b=20;
	
	public static void m1()
	{
		System.out.println("Concrete method static");
	}
	
	public void m2()
	{
		System.out.println("Concrete method instance");
	}
	
	static
	{
		System.out.println("static Block");
	}
	
	{
		System.out.println("Instance block");
	}
	
	public Test()
	{
		System.out.println("Constructor");
	}
	
	public abstract void m3();
	{
		System.out.println("Abstract Method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
