package java_programes;
import java.util.*;


public class FinallyDemo {
	public static void main(String args[])
	{
	Scanner sc=new Scanner(System.in);
	try
	{
		int a=sc.nextInt();
		int b=sc.nextInt();
		int res=a/b;
		System.out.println(res);
		
	}
	/*catch(Exception e)
	{
		System.out.println("Exceprion raises");
	}*/
	finally
	{
		System.out.println("Statement from Finally block");
	}
	System.out.println("after try catch");
	}
	
	

}
