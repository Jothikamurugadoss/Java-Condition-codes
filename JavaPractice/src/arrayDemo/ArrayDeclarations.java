package arrayDemo;

public class ArrayDeclarations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {10,20,30,40,50,60,70,80,40};//literal way
		//int array[]=new int[10]-->using new keyword for array declarations
		
		int size=a.length-1;
		
		System.out.println("array Size ="+size);
		System.out.println("Elements of the Array");
		
		for(int i=0;i<=size;i++)
		{
			System.out.println(a[i]);
		}
		 System.out.println("For Each Loop");
		 
		 for(int aa:a)
		 {
			 System.out.println(aa);
		 }
	}

}
