package java_programes;

public class String_chararray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String_chararray s1=new String_chararray();
		char  []str= {65,66,67,68,65};
		byte []b1= {65,66,67,68,69};
		String str1=new String(str);
		String str2=new String(b1);
		System.out.println(str1);
		System.out.println(str2);
		byte []b2=str2.getBytes();
		char []str3=str1.toCharArray();
		for(int i=0;i<b2.length;i++)
		{
		System.out.print(b2[i]+" ");
		}
		for(int i=0;i<str3.length;i++)
		{
			System.out.print(str3[i]+" ");
		}
		System.out.println(str1.charAt(0));
		System.out.println(str2.indexOf('A'));
		System.out.println(str2.indexOf('Z'));
		System.out.println(str1.lastIndexOf('A'));
		System.out.println(str2.codePointAt(0));
		String str5=String.valueOf(str);//factory method used to create objects;
		System.out.println(str5);
		String str6="codegnane IT solutions pvt ltd";
		String []k=str6.split(" ");
		for(int i=0;i<str3.length;i++)
		{
			System.out.println(k[i]);
		}
		
		
		
	}

}
