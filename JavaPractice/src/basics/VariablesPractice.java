package basics;

public class VariablesPractice {
	
	static int a=15;//<----Global variable //to call static use classname
	int b;	//default value=0		//to call instance variable create object
	
	public static void add()
	{
		int var1=7; //<----local variable
		int var2=12;
		System.out.println(VariablesPractice.a+var2);
	}
	
	public static void sub()
	{
		int var3=5;
		int var4=0;
		System.out.println(var3-var4);
	}
	
	public void mul()
	{
		int var6=5;
		System.out.println(VariablesPractice.a*var6);
	}
	
	public void div()
	{
		int var5=15;
		System.out.println(VariablesPractice.a/var5);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VariablesPractice.add();
		new VariablesPractice().mul();
		new VariablesPractice().div();
		VariablesPractice.sub();
	}

}
