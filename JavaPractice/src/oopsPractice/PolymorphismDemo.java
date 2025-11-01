package oopsPractice;

public class PolymorphismDemo {
	

	public static void add()
	{
		System.out.println("I am a method with no arguments");
	}
	
	public static void add(int a)
	{
		System.out.println("I am a method with one argument ");
	}
	
	public static void add(float a)
	{
		System.out.println("I am a method with one float argument");
	}
	
	public static void add(int a,int b)
	{
		System.out.println(a+b);
	}
	
	public static void add(char a)
	{
		System.out.println(a+'k');
	}
	
	public static void add(String a)
	{
		System.out.println(a+"Developer");
	}
	
	public static void add(float a,float b)
	{
		System.out.println(a+b);
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		
		add();
		add(2);
		add(2,2);
		add('d');
		add("java");
		add(7.2f,6.5f);
		
}
}
