package exceptionHandling;

public class ExceptionSample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4};
		int b=0;
		try
		{
			System.out.println(a[2]/b);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Infinity");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Please give index between 0 to 3");
		}
		catch(Exception e)
		{
			System.out.println("check your code");
		}
		finally
		{
			System.out.println("I am always executable");
		}

	}

}
