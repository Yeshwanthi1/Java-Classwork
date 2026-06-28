package java_programes;

public class StringComparision {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="codegnan";
		String str2=new String("codegnan");
		String str3=new String("codegnan");
		String str4="codegnan";
		String str5=str2.intern();
		if(str1==str2)
		{
			System.out.println("Both are equal");
		}
		else
		{
			System.out.println("Bothe are not equal");
		}
		System.out.println(str1==str3);
		System.out.println(str1==str4);
		System.out.println(str2==str5);
	}

}
