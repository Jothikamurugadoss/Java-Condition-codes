package stringDemo;

public class StringReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Pythondeveloper";
		int size=s.length()-1;
		System.out.println(size);
		for(int i=0;i<=size;i++)
		{
			System.out.println(s.charAt(i));//.charAt(i) is a method that returns the character at position i.
		}
		System.out.println();

	}

}
