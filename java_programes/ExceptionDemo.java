package java_programes;
import java.util.*;

public class ExceptionDemo {
	public void sampleException()
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		try {
		int res=a/b;
		System.out.println("the value of res is "+res);
		}
		catch(Exception e)
		{
			System.out.println("Exception raises"+e+"****"+e.getMessage());
			e.printStackTrace();
			
		}
		
		System.out.println("After rising exception");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExceptionDemo e=new ExceptionDemo();
		e.sampleException();
		

	}

}
