package stringDemo;

public class StringPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="Java";//object creation without new keyword
		String s2="Tester";
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.toLowerCase());
		System.out.println(s1.toUpperCase());
		System.out.println(s1.repeat(20));
		System.out.println(s1.charAt(2));
		System.out.println(s2.lastIndexOf('e'));
		System.out.println(s2.indexOf('e'));
		System.out.println(s1.concat(s2));
		System.out.println(s1);
		System.out.println(s1.length());
		System.out.println(s1.contains("av"));
		System.out.println(s2.endsWith("er"));
		System.out.println(s1.startsWith("Ja"));
		System.out.println(s2);
	}

}
