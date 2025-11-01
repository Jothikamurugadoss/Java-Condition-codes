package basics;

public class MethodsPractice {
	
	public static void m1()
	{
		System.out.println("I am static method 1");
		//new MethodsPractice().m4();
	}
	
	public void m2()
	{
		System.out.println("I am instance method 2");
	}
	
	public static void m3()
	{
		System.out.println("I am static method 3");
		new MethodsPractice().m2();
	}

	public void m4()
	{
		System.out.println("I am instance method 4");
		MethodsPractice.m1();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodsPractice.m3();
		new MethodsPractice().m4();

	}
	
	static
	{
		System.out.println("I am a static block");
	}
	
	{
		System.out.println("I am a instance block");
	}
	
	public MethodsPractice()
	{
		System.out.println("I am a constructor");
	}

}
