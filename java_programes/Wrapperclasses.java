package java_programes;

public class Wrapperclasses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte b1=10;
		byte b2=20;
		Byte obj2=new Byte(b1);
		Byte obj1=10;
		System.out.println(obj1+" "+obj2);
		if(obj2==obj1)
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not equal");
		}
		System.out.println(Byte.MAX_VALUE);
		System.out.println(Byte.MIN_VALUE);
		System.out.println(Byte.SIZE);
		String str=obj1.toString();
		byte b4=Byte.parseByte(str);
		System.out.println(str+" "+b4);
		
	}

}
