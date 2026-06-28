package java_programes;
import java.util.*;

public class Exception_task {
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		try
		{
			int res=a/b;
			System.out.println("res value is "+res);
			try
			{
				int []arr= {1,2,3,4,5};
				arr[10]=100;
			}
			catch(ArrayIndexOutOfBoundsException e)
			{
				System.out.println("Array Index out od bounds "+e);
			}
			finally
			{
				System.out.println("Inner finnally");
			}
		}
		catch(ArithmeticException k)
		{
			System.out.println("Arithemetic exception "+k);
		}
		finally
		{
			System.out.println("Outer finally");
		}
	}
	

}
