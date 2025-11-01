package arrayDemo;

public class MemoryWasstage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int array[]=new int[1000];
		
		array[0]=100;
		array[1]=500;
		array[599]=600;
		
		int arraySize=array.length;
		
		for(int i=0;i<arraySize;i++)
		{
			System.out.println(array[i]);
		}
		System.out.println("=================");
		
		for(int aa:array)
		{
			System.out.println(aa);
		}
	}

}
