package basics;

public class ArguementsPassing {
	
	public static void add(int a,int b,int c,int d)
	{
		System.out.println(a+b+c);
	}
	
	public static void sub(int a,int b)
	{
		System.out.println(a-b);
	}
	
	public void  mul(int a,int b)
	{
		System.out.println(a*b);
	}
	
	public void div(int a,int b)
	{
		System.out.println(b/a);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		add(10,7,7,4); //static method so direct arguments passing
		sub(25,17);
		new ArguementsPassing().mul(12, 5);
		new ArguementsPassing().div(3, 30);
		
	}

}
