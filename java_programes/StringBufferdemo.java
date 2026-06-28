package java_programes;

public class StringBufferdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer str1=new StringBuffer();
		System.out.println(str1.capacity());
		System.out.println(str1.length());
		str1.append("computercomputerr");
		System.out.println(str1.capacity());
		System.out.println(str1.length());
		StringBuffer str2=new StringBuffer("computer");
		System.out.println(str2.capacity());
		System.out.println(str2.length());
		str2.trimToSize();
		System.out.println("after trimming"+str2.capacity());
		System.out.println("after trimming"+str2.length());
		str2.setLength(7);
		
		System.out.println(str2);
		System.out.println(str2.capacity());
		StringBuffer s1=new StringBuffer("code");
		StringBuffer s2=new StringBuffer("code");
		
		System.out.println(s1.equals(s2));
		s1.delete(2,3);
		System.out.println(s1);
		
		
	}

}
