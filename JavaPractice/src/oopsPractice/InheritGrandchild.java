package oopsPractice;

public class InheritGrandchild extends InheritChild{
	
	int x=50;
	static String y;
	
	public void m7()
	{
		System.out.println("Grand child method 7");
	}
	
	public void m8()
	{
		System.out.println("Grand child method 8");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InheritGrandchild gc=new InheritGrandchild();
		gc.m7();
		gc.m4();
		gc.m1();

	}

}
